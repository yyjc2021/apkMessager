package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.GdT */
/* loaded from: classes7.dex */
public final class C34675GdT implements CallerContextable {
    public static final String __redex_internal_original_name = "MontageOmnistoreCacheUpdater";
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C273418w A07;
    public C1OF A08;
    public G9Z A09;
    public C64N A0A;
    public GB5 A0B;
    public Set A0C;
    public Set A0D;
    public Set A0E;

    static {
        C24750yX.A0C(C34675GdT.class.getName());
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r19v0 X.GdT) */
    public static final synchronized C32746Faj A00(C34675GdT c34675GdT, C32982Fgf c32982Fgf) {
        ImmutableList immutableListA0c;
        ImmutableList immutableListA0c2;
        C32746Faj c32746FajA00;
        Message messageA08;
        synchronized (c34675GdT) {
            GB5 gb5 = c34675GdT.A0B;
            C24750yX.A0G(c32982Fgf, 0);
            String strA01 = GFD.A01(c32982Fgf);
            ImmutableList immutableListA01 = C1C4.A01(ImmutableList.builder());
            C273418w.A0G(gb5.A02);
            FbUserSession fbUserSession = gb5.A00;
            C24750yX.A0G(fbUserSession, 1);
            C32421FJo c32421FJo = c32982Fgf.A02;
            C24750yX.A0C(c32421FJo);
            ThreadKey threadKeyA0E = ThreadKey.A0E(GFB.A00(fbUserSession, c32421FJo));
            try {
                GTF gtf = gb5.A04;
                ImmutableList immutableList = c32982Fgf.A03;
                C24750yX.A0C(immutableList);
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C4GG c4ggA0e = C18N.A0e(immutableList);
                while (c4ggA0e.hasNext()) {
                    C32423FJq c32423FJq = (C32423FJq) c4ggA0e.next();
                    C24750yX.A0F(c32423FJq);
                    Message messageA0I = gtf.A0I(fbUserSession, threadKeyA0E, c32423FJq);
                    if (!gtf.A03.A0G(messageA0I)) {
                        builderA0x.add((Object) messageA0I);
                    }
                }
                ImmutableList immutableListReverse = builderA0x.build().reverse();
                C24750yX.A0C(immutableListReverse);
                C5T1 c5t1 = new C5T1();
                c5t1.A00 = threadKeyA0E;
                c5t1.A01(immutableListReverse);
                c5t1.A03 = true;
                immutableListA0c = c5t1.A00().A01.reverse();
                C24750yX.A0C(immutableListA0c);
            } catch (Exception e) {
                C273418w.A06(gb5.A01).softReport(GB5.A06, e.getMessage(), e);
                immutableListA0c = C18N.A0c();
            }
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList.m410of();
            C6GH c6gh = gb5.A05;
            FbUserSession fbUserSession2 = gb5.A00;
            ImmutableList immutableListA0E = c6gh.A0E(fbUserSession2, immutableListA0c);
            if (immutableListA0E != null) {
                AbstractC165617oR.A19(gb5.A02, fbUserSession2, 1);
                C32421FJo c32421FJo2 = c32982Fgf.A02;
                if (c32421FJo2 == null) {
                    throw AnonymousClass001.A0O();
                }
                long jA00 = GFB.A00(fbUserSession2, c32421FJo2);
                C32421FJo c32421FJo3 = c32982Fgf.A02;
                int iA05 = c32421FJo3.A05();
                MontageBucketInfo montageBucketInfo = new MontageBucketInfo(immutableListA0E, immutableListA01, C18P.A0s("seenByUserList", hashSetA0x, hashSetA0x), iA05 != 0 ? ECQ.A02(c32421FJo3, iA05) : 0, jA00, false);
                FXG fxg = gb5.A03;
                FbUserSession fbUserSession3 = gb5.A00;
                C32421FJo c32421FJo4 = c32982Fgf.A02;
                boolean zA0D = c32421FJo4.A0D();
                UserKey userKeyA0a = C18N.A0a(strA01);
                int iA052 = c32421FJo4.A05();
                int iA02 = iA052 != 0 ? ECQ.A02(c32421FJo4, iA052) : 0;
                C24750yX.A0G(fbUserSession3, 0);
                C6GH c6gh2 = fxg.A01;
                if (zA0D) {
                    FV0 fv0 = fxg.A02;
                    ImmutableList immutableListA00 = montageBucketInfo.A00();
                    C24750yX.A0C(immutableListA00);
                    ImmutableList immutableListA012 = AbstractC30354EJm.A01(montageBucketInfo.A02);
                    if (immutableListA012 == null || (messageA08 = ((C6GH) fv0.A00.get()).A08(immutableListA012)) == null) {
                        immutableListA0c2 = C18N.A0c();
                    } else {
                        fv0.A00.get();
                        immutableListA0c2 = AbstractC139246fZ.A01(C6GH.A02(messageA08, immutableListA00));
                    }
                } else {
                    immutableListA0c2 = null;
                }
                MontageBucketPreview montageBucketPreviewA0B = c6gh2.A0B(fbUserSession3, montageBucketInfo, immutableListA0c2, iA02, zA0D);
                C34210GCq c34210GCq = new C34210GCq();
                c34210GCq.A01 = montageBucketInfo;
                c34210GCq.A03 = userKeyA0a;
                c34210GCq.A04 = Boolean.valueOf(zA0D);
                c34210GCq.A00 = montageBucketInfo.A01;
                c34210GCq.A02 = montageBucketPreviewA0B;
                c32746FajA00 = c34210GCq.A00();
                if (c32746FajA00.A04) {
                    c34675GdT.A02.get();
                    C32746Faj c32746FajA05 = c34675GdT.A0A.A05(c32746FajA00.A00);
                    if (c32746FajA05 != null && c32746FajA05.A04) {
                        if (!c32746FajA00.A04) {
                            throw AnonymousClass001.A0P("Check failed.");
                        }
                        MontageBucketInfo montageBucketInfo2 = c32746FajA05.A01;
                        MontageBucketInfo montageBucketInfo3 = c32746FajA00.A01;
                        ImmutableList immutableList2 = montageBucketInfo2.A02;
                        C24750yX.A0C(immutableList2);
                        ImmutableList immutableList3 = montageBucketInfo3.A02;
                        C24750yX.A0C(immutableList3);
                        HashSet hashSetA0x2 = AnonymousClass001.A0x();
                        C4GG c4ggA0e2 = C18N.A0e(immutableList3);
                        while (c4ggA0e2.hasNext()) {
                            String str = ((MontageCard) c4ggA0e2.next()).A0K;
                            if (str != null) {
                                hashSetA0x2.add(str);
                            }
                        }
                        ImmutableList.Builder builder = ImmutableList.builder();
                        builder.addAll(immutableList3);
                        C4GG c4ggA0e3 = C18N.A0e(immutableList2);
                        while (c4ggA0e3.hasNext()) {
                            MontageCard montageCard = (MontageCard) c4ggA0e3.next();
                            if (montageCard.A02 == 1 && !AbstractC12100Xa.A15(hashSetA0x2, montageCard.A0K)) {
                                builder.add((Object) montageCard);
                            }
                        }
                        C34210GCq c34210GCq2 = new C34210GCq();
                        c34210GCq2.A01(c32746FajA00);
                        new HashSet();
                        boolean z = montageBucketInfo3.A05;
                        long j = montageBucketInfo3.A01;
                        int i = montageBucketInfo3.A00;
                        ImmutableList immutableList4 = montageBucketInfo3.A03;
                        HashSet hashSetA0y = C18N.A0y(montageBucketInfo3.A04);
                        ImmutableList immutableListBuild = builder.build();
                        if (immutableListBuild != null) {
                            c34210GCq2.A01 = new MontageBucketInfo(immutableListBuild, immutableList4, hashSetA0y, i, j, z);
                            c32746FajA00 = c34210GCq2.A00();
                        } else {
                            C2N6.A07(immutableListBuild, "cards");
                        }
                    }
                }
                MontageBucketPreview montageBucketPreview = c32746FajA00.A02;
                if (montageBucketPreview != null && !((C6GH) c34675GdT.A04.get()).A0I(montageBucketPreview.A04)) {
                    c34675GdT.A0A.A09(c32746FajA00);
                }
            } else {
                C2N6.A07(immutableListA0E, "cards");
            }
            throw C0RU.createAndThrow();
        }
        return c32746FajA00;
    }
}
