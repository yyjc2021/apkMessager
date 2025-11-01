package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.plugins.indexrail.full.IndexRailFullImplementation;
import com.facebook.messaging.graph.plugins.indexrail.truncated.IndexRailTruncatedImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GJG {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public C41681s6 A04;
    public C34116G7o A05;
    public IndexRailFullImplementation A06;
    public IndexRailTruncatedImplementation A07;
    public C1YE A08;
    public MigColorScheme A09;
    public ImmutableList A0A;
    public boolean A0B;
    public Object A0C;
    public Object A0D;

    /* JADX WARN: Removed duplicated region for block: B:22:0x007e A[Catch: Exception -> 0x0083, all -> 0x0089, TRY_LEAVE, TryCatch #1 {Exception -> 0x0083, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:17:0x0036, B:19:0x0047, B:21:0x0057, B:22:0x007e, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:34:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(GJG gjg) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (gjg.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gjg.A08;
            c1ye.A02("messaging.graph.indexrail.full.IndexRailFullImplementation");
            try {
                try {
                    C4H2 c4h2 = gjg.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.indexrail.GraphIndexrailKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33582Fs0.A00 != i || (bool = AbstractC33582Fs0.A01) == null) ? AbstractC33582Fs0.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = gjg.A01;
                        int i2 = gjg.A00;
                        ImmutableList immutableList = gjg.A0A;
                        int iA04 = AbstractC93754aD.A04(context, immutableList, 0);
                        if (context.getResources() != null) {
                            float f = D8C.A01;
                            if (D8C.A00(C18N.A0F(context), i2, immutableList.size())) {
                                C41681s6 c41681s6 = gjg.A04;
                                MigColorScheme migColorScheme = gjg.A09;
                                C34116G7o c34116G7o = gjg.A05;
                                FbUserSession fbUserSession = gjg.A02;
                                C24750yX.A0G(c41681s6, 1);
                                C18O.A1N(migColorScheme, iA04, fbUserSession);
                                IndexRailFullImplementation indexRailFullImplementation = new IndexRailFullImplementation();
                                indexRailFullImplementation.A01 = c41681s6;
                                indexRailFullImplementation.A03 = migColorScheme;
                                indexRailFullImplementation.A04 = immutableList;
                                indexRailFullImplementation.A02 = c34116G7o;
                                indexRailFullImplementation.A00 = fbUserSession;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                gjg.A06 = indexRailFullImplementation;
                                gjg.A0C = C1Y5.A02;
                            } else {
                                gjg.A0C = C1Y5.A03;
                            }
                        }
                    }
                } catch (Exception e) {
                    gjg.A0C = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gjg.A0C != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009d A[Catch: Exception -> 0x00a2, all -> 0x00a8, TRY_LEAVE, TryCatch #1 {Exception -> 0x00a2, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:17:0x0036, B:19:0x0049, B:21:0x0059, B:24:0x006b, B:26:0x0072, B:27:0x009d, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:39:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(GJG gjg) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (gjg.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gjg.A08;
            c1ye.A02("messaging.graph.indexrail.truncated.IndexRailTruncatedImplementation");
            try {
                try {
                    C4H2 c4h2 = gjg.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.indexrail.GraphIndexrailKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33582Fs0.A00 != i || (bool = AbstractC33582Fs0.A01) == null) ? AbstractC33582Fs0.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = gjg.A01;
                        int i2 = gjg.A00;
                        ImmutableList immutableList = gjg.A0A;
                        boolean z = gjg.A0B;
                        int iA04 = AbstractC93754aD.A04(context, immutableList, 0);
                        if (context.getResources() != null) {
                            float f = D8C.A01;
                            if (!D8C.A00(C18N.A0F(context), i2, immutableList.size())) {
                                int size = immutableList.size();
                                Resources resourcesA0F = C18N.A0F(context);
                                int i3 = size * 2;
                                int i4 = i3 % 3;
                                int i5 = (i3 / 3) + (z ? 1 : 0);
                                if (i4 > iA04) {
                                    i4 = 2;
                                }
                                if (D8C.A00(resourcesA0F, i2, i5 + i4)) {
                                    C41681s6 c41681s6 = gjg.A04;
                                    MigColorScheme migColorScheme = gjg.A09;
                                    C34116G7o c34116G7o = gjg.A05;
                                    FbUserSession fbUserSession = gjg.A02;
                                    C24750yX.A0G(c41681s6, iA04);
                                    C18O.A1P(migColorScheme, 3, fbUserSession);
                                    IndexRailTruncatedImplementation indexRailTruncatedImplementation = new IndexRailTruncatedImplementation();
                                    indexRailTruncatedImplementation.A00 = context;
                                    indexRailTruncatedImplementation.A02 = c41681s6;
                                    indexRailTruncatedImplementation.A04 = migColorScheme;
                                    indexRailTruncatedImplementation.A05 = immutableList;
                                    indexRailTruncatedImplementation.A06 = z;
                                    indexRailTruncatedImplementation.A03 = c34116G7o;
                                    indexRailTruncatedImplementation.A01 = fbUserSession;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    gjg.A07 = indexRailTruncatedImplementation;
                                    gjg.A0D = C1Y5.A02;
                                } else {
                                    gjg.A0D = C1Y5.A03;
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    gjg.A0D = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gjg.A0D != C1Y5.A03;
    }
}
