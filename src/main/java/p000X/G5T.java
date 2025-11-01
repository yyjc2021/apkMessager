package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messenger.neue.settings.namojieditflow.plugins.mesettings.profilesubheading.NamojiProfileSubheadingImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G5T {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C4H2 A03;
    public InterfaceC875145m A04;
    public C1YE A05;
    public InterfaceC36308HNj A06;
    public NamojiProfileSubheadingImplementation A07;
    public Object A08;

    public static boolean A00(G5T g5t) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (g5t.A08 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = g5t.A05;
            c1ye.A02("messenger.neue.settings.namojieditflow.mesettings.profilesubheading.NamojiProfileSubheadingImplementation");
            try {
                try {
                    C4H2 c4h2 = g5t.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messenger.neue.settings.namojieditflow.plugins.mesettings.NamojiMeSettingsKillswitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = FS8.A00;
                        if (i2 != i || (bool = FS8.A01) == null) {
                            if (FS8.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messenger.neue.settings.namojieditflow.mesettings.NamojiMeSettingsKillswitch");
                                try {
                                    try {
                                        C272118f.A01(68890);
                                        FS8.A01 = C18P.A0b(C1CO.A05(C1BN.A02()), 72341525736004598L);
                                        FS8.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = FS8.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = g5t.A02;
                        Context context = g5t.A00;
                        C0X0 c0x0 = g5t.A01;
                        InterfaceC36308HNj interfaceC36308HNj = g5t.A06;
                        C18Q.A0J(1, fbUserSession, context, c0x0, interfaceC36308HNj);
                        NamojiProfileSubheadingImplementation namojiProfileSubheadingImplementation = new NamojiProfileSubheadingImplementation();
                        namojiProfileSubheadingImplementation.A03 = fbUserSession;
                        namojiProfileSubheadingImplementation.A00 = context;
                        namojiProfileSubheadingImplementation.A01 = c0x0;
                        namojiProfileSubheadingImplementation.A05 = interfaceC36308HNj;
                        namojiProfileSubheadingImplementation.A04 = C273318u.A01(context, 101343);
                        namojiProfileSubheadingImplementation.A02 = new C34570Gbh(namojiProfileSubheadingImplementation, 12);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        g5t.A07 = namojiProfileSubheadingImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    g5t.A08 = obj;
                } catch (Exception e2) {
                    g5t.A08 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return g5t.A08 != C1Y5.A03;
    }
}
