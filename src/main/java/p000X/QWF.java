package p000X;

import android.app.Application;
import android.os.Build;
import android.util.Log;

/* loaded from: classes10.dex */
public final class QWF {
    public static final QWF A01 = new QWF();
    public final EnumC52197Pff A00;

    /* JADX WARN: Removed duplicated region for block: B:77:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public QWF() {
        EnumC52197Pff enumC52197Pff;
        String processName;
        String str = Build.MODEL;
        C24750yX.A0F(str);
        if (AbstractC18140lj.A0d(str, "MOS", false) || AbstractC18130li.A0V(str, "Colada", false) || AbstractC18130li.A0V(str, "Monaco", false)) {
            enumC52197Pff = EnumC52197Pff.A08;
        } else {
            String str2 = Build.DEVICE;
            C24750yX.A0D(str2);
            if (!AbstractC18130li.A0V(str2, "colada", false)) {
                if (AbstractC18140lj.A0d(str, "Saigon", false) || AbstractC18140lj.A0d(str, "Greatwhite", false) || AbstractC18140lj.A0d(str, "Hammerhead", false)) {
                    enumC52197Pff = EnumC52197Pff.A03;
                } else {
                    C14660dy c14660dy = C14660dy.A01;
                    C55299Rey c55299Rey = C55299Rey.A00;
                    synchronized (c14660dy) {
                        C24750yX.A0G(c55299Rey, 1);
                        processName = C14660dy.A00;
                        if (processName == null) {
                            processName = null;
                            try {
                                processName = Application.getProcessName();
                            } catch (Exception e) {
                                Log.e("ProcessName", "exception", e);
                            }
                            C14660dy.A00 = processName;
                        }
                    }
                    if (processName == null) {
                        enumC52197Pff = EnumC52197Pff.A04;
                    } else if (C24750yX.A0W("com.facebook.orca", 1, processName)) {
                        enumC52197Pff = EnumC52197Pff.A06;
                    } else if (C24750yX.A0W("com.whatsapp", 1, processName)) {
                        enumC52197Pff = EnumC52197Pff.A07;
                    } else if (C24750yX.A0W(AnonymousClass000.A00(20), 1, processName)) {
                        enumC52197Pff = EnumC52197Pff.A05;
                    }
                }
            }
        }
        this.A00 = enumC52197Pff;
    }
}
