package p000X;

import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;

/* renamed from: X.3lJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC78763lJ {
    public static final NotificationChannel A00(NotificationChannel notificationChannel) {
        if (notificationChannel == null) {
            return null;
        }
        String id = notificationChannel.getId();
        CharSequence name = notificationChannel.getName();
        int importance = notificationChannel.getImportance();
        boolean zShouldShowLights = notificationChannel.shouldShowLights();
        Integer numValueOf = Integer.valueOf(notificationChannel.getLightColor());
        boolean zShouldVibrate = notificationChannel.shouldVibrate();
        long[] vibrationPattern = notificationChannel.getVibrationPattern();
        Uri sound = notificationChannel.getSound();
        AudioAttributes audioAttributes = notificationChannel.getAudioAttributes();
        C24750yX.A0C(audioAttributes);
        return A01(audioAttributes, sound, name, numValueOf, id, notificationChannel.getGroup(), vibrationPattern, importance, zShouldShowLights, zShouldVibrate, notificationChannel.canShowBadge());
    }

    public static final NotificationChannel A01(AudioAttributes audioAttributes, Uri uri, CharSequence charSequence, Integer num, String str, String str2, long[] jArr, int i, boolean z, boolean z2, boolean z3) {
        NotificationChannel notificationChannel = new NotificationChannel(str, charSequence, i);
        if (str2 != null && str2.length() != 0) {
            notificationChannel.setGroup(str2);
        }
        if (z) {
            notificationChannel.enableLights(true);
            if (num != null) {
                notificationChannel.setLightColor(num.intValue());
            }
        } else {
            notificationChannel.enableLights(false);
        }
        if (z2) {
            notificationChannel.setVibrationPattern(jArr);
            notificationChannel.enableVibration(true);
        } else {
            notificationChannel.enableVibration(false);
        }
        notificationChannel.setSound(uri, audioAttributes);
        notificationChannel.setShowBadge(z3);
        return notificationChannel;
    }

    public static final void A02(String str, int... iArr) {
        for (int i : iArr) {
            C78753lI.A0G.put(Integer.valueOf(i), str);
        }
    }
}
