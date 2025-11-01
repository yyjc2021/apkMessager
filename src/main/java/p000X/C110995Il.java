package p000X;

import android.content.Context;
import com.facebook.pushlite.model.PushInfraMetaData;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;

/* renamed from: X.5Il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110995Il implements InterfaceC164307lv {
    public static final C110995Il A00 = new C110995Il();

    @Override // p000X.InterfaceC164307lv
    public String B6R() {
        return "pushability_healthcheck";
    }

    @Override // p000X.InterfaceC164307lv
    public Object Cj7(C110955Ih c110955Ih) {
        int i;
        C24750yX.A0G(c110955Ih, 0);
        try {
            QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
            if (C24750yX.areEqual(c110955Ih.A0D, "FBNS")) {
                if (qPLInstance != null) {
                    i = 875313348;
                    qPLInstance.markerEnd(i, (short) 2);
                }
            } else if (qPLInstance != null) {
                i = 875301323;
                qPLInstance.markerEnd(i, (short) 2);
            }
        } catch (Throwable unused) {
        }
        Context context = c110955Ih.A06;
        InterfaceC163817l6 interfaceC163817l6 = c110955Ih.A09;
        InterfaceC163817l6 interfaceC163817l62 = c110955Ih.A08;
        PushInfraMetaData pushInfraMetaData = c110955Ih.A07;
        String str = c110955Ih.A0D;
        Integer num = c110955Ih.A00;
        boolean z = c110955Ih.A03;
        boolean z2 = c110955Ih.A02;
        String str2 = c110955Ih.A0C;
        String str3 = c110955Ih.A0B;
        String str4 = c110955Ih.A0A;
        int i2 = c110955Ih.A05;
        int i3 = c110955Ih.A04;
        AbstractC93764aE.A0k(0, context, pushInfraMetaData, str);
        return new C110955Ih(context, pushInfraMetaData, interfaceC163817l6, interfaceC163817l62, num, str, str2, str3, str4, i2, i3, z, z2, false);
    }

    @Override // p000X.InterfaceC164307lv
    public boolean D8L(C110955Ih c110955Ih) {
        C24750yX.A0G(c110955Ih, 0);
        Long l = c110955Ih.A07.A03;
        return l != null && l.longValue() == 52;
    }
}
