package org.metatrans.apps.stroop.main;


import android.content.Context;

import org.metatrans.apps.stroop.cfg.mode.ConfigurationUtils_Mode;
import org.metatrans.apps.stroop.model.UserSettings;
import org.metatrans.commons.app.Application_Base;
import org.metatrans.commons.cfg.colours.IConfigurationColours;
import org.metatrans.commons.questionnaire.main.View_Question;
import org.metatrans.commons.questionnaire.model.GameData;


public class View_Question_Stroop extends View_Question {


    public View_Question_Stroop(Context context, IConfigurationColours _coloursCfg, GameData _gameData) {

        super(context, _coloursCfg, _gameData);
    }


    @Override
    protected boolean doColoringOfQuestionArea() {

        UserSettings settings = (UserSettings) Application_Base.getInstance().getUserSettings();

        if (settings.modeID == ConfigurationUtils_Mode.MODE_GETCOLOR) {

            return false;
        }

        return true;
    }
}
