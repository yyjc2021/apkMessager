package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.xsharelibraries.creation.plugins.mediaediting.plugins.defaultlayers.preprocessor.HTMomentsMediaEditingDefaultLayersPreprocessorImplementation;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JUM {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public HTMomentsMediaEditingDefaultLayersPreprocessorImplementation A04;
    public C1YE A05;
    public AnonymousClass636 A06;
    public List A07;
    public Object A08;

    public static boolean A00(JUM jum) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        AnonymousClass636 anonymousClass636;
        Boolean boolBZU;
        if (jum.A08 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = jum.A05;
            c1ye.A02("messaging.highlightstab.xsharelibraries.creation.mediaediting.defaultlayers.preprocessor.HTMomentsMediaEditingDefaultLayersPreprocessorImplementation");
            try {
                try {
                    C4H2 c4h2 = jum.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.highlightstab.xsharelibraries.creation.plugins.mediaediting.plugins.defaultlayers.HighlightstabXsharelibrariesCreationMediaeditingDefaultlayersKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = J1W.A00;
                        if (i2 != i || (bool = J1W.A01) == null) {
                            if (J1W.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.highlightstab.xsharelibraries.creation.mediaediting.defaultlayers.HighlightstabXsharelibrariesCreationMediaeditingDefaultlayersKillSwitch");
                                try {
                                    try {
                                        J1W.A01 = true;
                                        J1W.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = J1W.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue && (anonymousClass636 = jum.A06) == AnonymousClass636.A05) {
                        Context context = jum.A01;
                        FbUserSession fbUserSession = jum.A02;
                        List list = jum.A07;
                        AbstractC93764aE.A0j(1, context, fbUserSession, list);
                        HTMomentsMediaEditingDefaultLayersPreprocessorImplementation hTMomentsMediaEditingDefaultLayersPreprocessorImplementation = new HTMomentsMediaEditingDefaultLayersPreprocessorImplementation();
                        hTMomentsMediaEditingDefaultLayersPreprocessorImplementation.A00 = context;
                        hTMomentsMediaEditingDefaultLayersPreprocessorImplementation.A01 = fbUserSession;
                        hTMomentsMediaEditingDefaultLayersPreprocessorImplementation.A03 = list;
                        hTMomentsMediaEditingDefaultLayersPreprocessorImplementation.A02 = anonymousClass636;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        jum.A04 = hTMomentsMediaEditingDefaultLayersPreprocessorImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    jum.A08 = obj;
                } catch (Exception e2) {
                    jum.A08 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return jum.A08 != C1Y5.A03;
    }
}
