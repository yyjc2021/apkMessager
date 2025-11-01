package p000X;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.Resources;
import android.provider.Settings;
import android.speech.tts.TextToSpeech;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.CaptioningManager;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes9.dex */
public abstract class N4I {
    public static C2L6 A00(AccessibilityServiceInfo accessibilityServiceInfo) {
        int length;
        String str;
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
        int i = accessibilityServiceInfo.eventTypes;
        C77173i9 c77173i9A0W = AbstractC44810L6p.A0W(c38941mF);
        while (i != 0) {
            int iNumberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(i);
            String strEventTypeToString = AccessibilityEvent.eventTypeToString(iNumberOfTrailingZeros);
            if (!strEventTypeToString.equals("")) {
                c77173i9A0W.A0i(strEventTypeToString);
            }
            i &= iNumberOfTrailingZeros ^ (-1);
        }
        if (c77173i9A0W._children.size() > 0) {
            c2l6A0w.A0i(c77173i9A0W, "event_type");
        }
        int i2 = accessibilityServiceInfo.feedbackType;
        C77173i9 c77173i9A0W2 = AbstractC44810L6p.A0W(c38941mF);
        while (i2 != 0) {
            int iNumberOfTrailingZeros2 = 1 << Integer.numberOfTrailingZeros(i2);
            int i3 = iNumberOfTrailingZeros2;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            String str2 = "[";
            while (true) {
                sbA0k.append(str2);
                while (i3 > 0) {
                    int iNumberOfTrailingZeros3 = 1 << Integer.numberOfTrailingZeros(i3);
                    i3 &= iNumberOfTrailingZeros3 ^ (-1);
                    if (sbA0k.length() > 1) {
                        AnonymousClass001.A1G(sbA0k);
                    }
                    if (iNumberOfTrailingZeros3 == 1) {
                        str2 = "FEEDBACK_SPOKEN";
                    } else if (iNumberOfTrailingZeros3 == 2) {
                        str2 = "FEEDBACK_HAPTIC";
                    } else if (iNumberOfTrailingZeros3 == 4) {
                        str2 = "FEEDBACK_AUDIBLE";
                    } else if (iNumberOfTrailingZeros3 == 8) {
                        str2 = "FEEDBACK_VISUAL";
                    } else if (iNumberOfTrailingZeros3 == 16) {
                        str2 = "FEEDBACK_GENERIC";
                    }
                }
                break;
            }
            String strA0e = AnonymousClass001.A0e("]", sbA0k);
            if (!strA0e.equals("[]")) {
                c77173i9A0W2.A0i(strA0e);
            }
            i2 &= iNumberOfTrailingZeros2 ^ (-1);
        }
        if (c77173i9A0W2._children.size() > 0) {
            c2l6A0w.A0i(c77173i9A0W2, AbstractC76793hO.A00(69));
        }
        c2l6A0w.A0r("id", accessibilityServiceInfo.getId());
        C77173i9 c77173i9A0W3 = AbstractC44810L6p.A0W(c38941mF);
        int i4 = accessibilityServiceInfo.flags;
        while (i4 != 0) {
            int iNumberOfTrailingZeros4 = 1 << Integer.numberOfTrailingZeros(i4);
            if (iNumberOfTrailingZeros4 == 1) {
                str = "DEFAULT";
            } else if (iNumberOfTrailingZeros4 == 2) {
                str = "FLAG_INCLUDE_NOT_IMPORTANT_VIEWS";
            } else if (iNumberOfTrailingZeros4 == 4) {
                str = "FLAG_REQUEST_TOUCH_EXPLORATION_MODE";
            } else if (iNumberOfTrailingZeros4 == 8) {
                str = "FLAG_REQUEST_ENHANCED_WEB_ACCESSIBILITY";
            } else if (iNumberOfTrailingZeros4 == 16) {
                str = "FLAG_REPORT_VIEW_IDS";
            } else if (iNumberOfTrailingZeros4 == 32) {
                str = "FLAG_REQUEST_FILTER_KEY_EVENTS";
            } else {
                i4 &= iNumberOfTrailingZeros4 ^ (-1);
            }
            c77173i9A0W3.A0i(str);
            i4 &= iNumberOfTrailingZeros4 ^ (-1);
        }
        if (c77173i9A0W3._children.size() > 0) {
            c2l6A0w.A0i(c77173i9A0W3, "flags");
        }
        C77173i9 c77173i9A0W4 = AbstractC44810L6p.A0W(c38941mF);
        int capabilities = accessibilityServiceInfo.getCapabilities();
        while (capabilities != 0) {
            int iNumberOfTrailingZeros5 = 1 << Integer.numberOfTrailingZeros(capabilities);
            String str3 = iNumberOfTrailingZeros5 != 1 ? iNumberOfTrailingZeros5 != 2 ? iNumberOfTrailingZeros5 != 4 ? iNumberOfTrailingZeros5 != 8 ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : "CAPABILITY_CAN_FILTER_KEY_EVENTS" : "CAPABILITY_CAN_REQUEST_ENHANCED_WEB_ACCESSIBILITY" : "CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION" : "CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT";
            if (!str3.equals(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID)) {
                c77173i9A0W4.A0i(str3);
            }
            capabilities &= iNumberOfTrailingZeros5 ^ (-1);
        }
        if (c77173i9A0W4._children.size() > 0) {
            c2l6A0w.A0i(c77173i9A0W4, "capabilities");
        }
        c2l6A0w.A0o("notification_timeout", accessibilityServiceInfo.notificationTimeout);
        String[] strArr = accessibilityServiceInfo.packageNames;
        C77173i9 c77173i9A0W5 = AbstractC44810L6p.A0W(c38941mF);
        if (strArr != null && (length = strArr.length) > 0) {
            int i5 = 0;
            do {
                c77173i9A0W5.A0i(strArr[i5]);
                i5++;
            } while (i5 < length);
            c2l6A0w.A0i(c77173i9A0W5, "package_names");
        }
        return c2l6A0w;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2L6 A01(Context context) {
        boolean z;
        C77173i9 c77173i9A0W;
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        C77173i9 c77173i9A0W2;
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getApplicationContext().getSystemService("accessibility");
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w.A0m("font_scale", Settings.System.getFloat(context.getContentResolver(), "font_scale", 1.0f));
        int i = Resources.getSystem().getConfiguration().keyboard;
        int i2 = Resources.getSystem().getConfiguration().keyboard;
        if (Resources.getSystem().getConfiguration().hardKeyboardHidden == 1 && (i2 == 2 || i2 == 3)) {
            c2l6A0w.A0r("hardware_keyboard", i == 2 ? "qwerty" : "12key");
        }
        c2l6A0w.A0s("display_inversion", Settings.Secure.getInt(context.getContentResolver(), "accessibility_display_inversion_enabled", 0) != 0);
        C77173i9 c77173i9A0W3 = AbstractC44810L6p.A0W(c38941mF);
        TextToSpeech textToSpeech = new TextToSpeech(context, new C48775Nak());
        for (TextToSpeech.EngineInfo engineInfo : textToSpeech.getEngines()) {
            C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w2.A0r("name", engineInfo.name);
            c2l6A0w2.A0r("label", engineInfo.label);
            boolean zEquals = engineInfo.name.equals(textToSpeech.getDefaultEngine());
            c2l6A0w2.A0s("is_default", zEquals);
            if (zEquals) {
                Locale defaultLanguage = textToSpeech.getDefaultLanguage();
                if (defaultLanguage != null) {
                    c2l6A0w2.A0r("default_language", defaultLanguage.toString());
                }
                Set<Locale> availableLanguages = textToSpeech.getAvailableLanguages();
                if (availableLanguages != null) {
                    C77173i9 c77173i9A0W4 = AbstractC44810L6p.A0W(c38941mF);
                    for (Locale locale : availableLanguages) {
                        if (locale != null) {
                            c77173i9A0W4.A0i(locale.toString());
                        }
                    }
                    c2l6A0w2.A0i(c77173i9A0W4, "supported_languages");
                }
            }
            c77173i9A0W3.A0h(c2l6A0w2);
        }
        textToSpeech.shutdown();
        c2l6A0w.A0i(c77173i9A0W3, "tts_engines");
        CaptioningManager captioningManager = (CaptioningManager) context.getSystemService("captioning");
        if (captioningManager != null) {
            z = captioningManager.isEnabled();
        }
        c2l6A0w.A0s("captions_enabled", z);
        if (AbstractC879047q.A01(context, true)) {
            c2l6A0w.A0s("accessibility_enabled", true);
            c2l6A0w.A0s("touch_exploration_enabled", AbstractC879047q.A00(context));
            List<AccessibilityServiceInfo> installedAccessibilityServiceList = accessibilityManager.getInstalledAccessibilityServiceList();
            if (installedAccessibilityServiceList == null || installedAccessibilityServiceList.size() == 0) {
                c77173i9A0W = null;
            } else {
                c77173i9A0W = AbstractC44810L6p.A0W(c38941mF);
                Iterator<AccessibilityServiceInfo> it = installedAccessibilityServiceList.iterator();
                while (it.hasNext()) {
                    c77173i9A0W.A0h(A00(it.next()));
                }
            }
            c2l6A0w.A0i(c77173i9A0W, "installed_services");
            if (AbstractC879047q.A01(context, true)) {
                enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
                if (enabledAccessibilityServiceList == null) {
                    c77173i9A0W2 = null;
                    c2l6A0w.A0i(c77173i9A0W2, "enabled_services");
                }
            } else {
                enabledAccessibilityServiceList = AnonymousClass001.A0t();
            }
            if (enabledAccessibilityServiceList.size() != 0) {
                c77173i9A0W2 = AbstractC44810L6p.A0W(c38941mF);
                Iterator<AccessibilityServiceInfo> it2 = enabledAccessibilityServiceList.iterator();
                while (it2.hasNext()) {
                    c77173i9A0W2.A0h(A00(it2.next()));
                }
            }
            c2l6A0w.A0i(c77173i9A0W2, "enabled_services");
        }
        return c2l6A0w;
    }
}
