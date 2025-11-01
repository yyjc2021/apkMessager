package p000X;

import java.lang.reflect.Method;

/* renamed from: X.Fog, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33387Fog {
    public static final String A00(String str) {
        try {
            Method method = (Method) GQ5.A01.getValue();
            Object objInvoke = method != null ? method.invoke(null, "debug.supernova.videocalling.video.bitrate.ladder", str) : null;
            String str2 = objInvoke instanceof String ? (String) objInvoke : null;
            return str2 == null ? str : str2;
        } catch (Exception e) {
            AbstractC95744e2.A01.A02("SystemPropertiesService", AbstractC10760Rg.A0Z("Exception getting prop ", "debug.supernova.videocalling.video.bitrate.ladder"), e);
            return str;
        }
    }
}
