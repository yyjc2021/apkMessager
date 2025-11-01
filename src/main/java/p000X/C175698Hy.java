package p000X;

import android.content.Context;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.model.ModelPathsHolder;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Hy */
/* loaded from: classes5.dex */
public final class C175698Hy {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final LinkedBlockingQueue A07;
    public final FbUserSession A08;

    public C175698Hy(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A08 = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A05 = C273318u.A01(contextA00, 114902);
        this.A06 = C273318u.A00(16396);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A00 = contextA002;
        this.A01 = C273518x.A00(131745);
        this.A04 = C273518x.A00(65663);
        this.A02 = C273518x.A00(131160);
        this.A03 = C273318u.A00(68171);
        this.A07 = new LinkedBlockingQueue();
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00d7 A[PHI: r8
      0x00d7: PHI (r8v2 java.lang.String) = (r8v0 java.lang.String), (r8v6 java.lang.String) binds: [B:55:0x00d2, B:40:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C209529xi A00(InterfaceC50530OXb interfaceC50530OXb, C53710QYr c53710QYr, C9YP c9yp, C175698Hy c175698Hy, EffectItem effectItem, String str) {
        String str2;
        C52788PtO c52788PtO = effectItem.A0D;
        String str3 = null;
        if (c52788PtO == null || c52788PtO.A00() == null) {
            return null;
        }
        C273418w.A0G(c175698Hy.A03);
        boolean zA00 = C8BV.A00(c175698Hy.A08);
        String str4 = ((BaseItem) effectItem).A09;
        boolean zA04 = effectItem.A04();
        String str5 = "";
        if (zA04) {
            str2 = "1004";
            if (!zA00) {
                str3 = effectItem.A0W;
                if (str3 == null) {
                    str3 = str4;
                }
                str5 = effectItem.A0X;
            }
        } else {
            str2 = str4;
            if (zA00) {
                str2 = "";
            }
        }
        C48303Myv c48303Myv = c52788PtO.A00;
        C52436PnH c52436PnH = c52788PtO.A01;
        A2S a2s = new A2S();
        C24750yX.A0F(str4);
        a2s.A05(str4);
        C24750yX.A0F(str2);
        if (str2 == null || str2.isEmpty()) {
            str2 = ConstantsKt.CAMERA_ID_FRONT;
        }
        a2s.A0P = str2;
        a2s.A06(str3);
        a2s.A0d = ((C52635Pqh) c52788PtO.A06.get(0)).A00;
        a2s.A0e = ImmutableMap.copyOf(c52436PnH.A00);
        a2s.A0n = c52436PnH.A01;
        a2s.A03 = interfaceC50530OXb;
        a2s.A0i = effectItem.A0o;
        a2s.A0R = str5;
        a2s.A0E = c52788PtO.A00();
        a2s.A09 = str;
        a2s.A0D = c52788PtO.A04;
        a2s.A0F = c52788PtO.A05;
        a2s.A05 = c9yp;
        a2s.A0j = false;
        VersionedCapability versionedCapability = VersionedCapability.Facetracker;
        Map map = c48303Myv.A00;
        a2s.A00((ModelPathsHolder) map.get(versionedCapability));
        a2s.A02((ModelPathsHolder) map.get(VersionedCapability.FaceExpressionFitting));
        ModelPathsHolder modelPathsHolder = (ModelPathsHolder) map.get(VersionedCapability.FaceExpressionFittingRTRRetargeting);
        if (modelPathsHolder != null) {
            a2s.A0X = modelPathsHolder.getModelPath(C9ZA.A0h);
        }
        a2s.A01((ModelPathsHolder) map.get(VersionedCapability.FaceWave));
        a2s.A04((ModelPathsHolder) map.get(VersionedCapability.Segmentation));
        a2s.A03((ModelPathsHolder) map.get(VersionedCapability.HairSegmentation));
        a2s.A0l = zA04;
        if (c53710QYr != null) {
            a2s.A04 = c53710QYr;
        }
        return new C209529xi(a2s);
    }

    public static final void A01(C175698Hy c175698Hy) {
        C200499ei c200499ei = (C200499ei) c175698Hy.A07.peek();
        EffectItem effectItem = c200499ei.A02;
        C190818yd c190818yd = new C190818yd(4, effectItem, c175698Hy, c200499ei.A01);
        EnumC44898LAw enumC44898LAw = effectItem.A0G;
        if (enumC44898LAw == null || enumC44898LAw.ordinal() != 0) {
            return;
        }
        C40290J8l c40290J8l = (C40290J8l) C273418w.A0D(c175698Hy.A05);
        InterfaceC44080Kql interfaceC44080Kql = c200499ei.A00;
        boolean z = c200499ei.A04;
        String str = c200499ei.A03;
        FbUserSession fbUserSession = c175698Hy.A08;
        C24750yX.A0G(str, 3);
        C273418w.A0G(c40290J8l.A02);
        boolean zA00 = C8BV.A00(fbUserSession);
        if (effectItem.A02(zA00) == null) {
            throw AnonymousClass001.A0L("The effect is not a mask.");
        }
        String str2 = ((BaseItem) effectItem).A09;
        C24750yX.A0F(str2);
        SettableFuture settableFutureA0f = C18N.A0f();
        synchronized (c40290J8l) {
            c40290J8l.A05.put(str2, EnumC39817IvO.A03);
        }
        ((MY6) C273418w.A0D(c40290J8l.A01)).A00(new NiC(interfaceC44080Kql, c40290J8l, effectItem, settableFutureA0f, str, str2, z, zA00));
        C1E6.A0D(c190818yd, settableFutureA0f);
    }

    public final synchronized EnumC39817IvO A02(EffectItem effectItem) {
        EnumC39817IvO enumC39817IvO;
        Object obj;
        if (effectItem == null) {
            enumC39817IvO = EnumC39817IvO.A06;
        } else {
            String str = ((BaseItem) effectItem).A09;
            if (str == null || str.length() == 0) {
                enumC39817IvO = EnumC39817IvO.A02;
            } else {
                EnumC39817IvO enumC39817IvO2 = EnumC39817IvO.A04;
                EnumC44898LAw enumC44898LAw = effectItem.A0G;
                if (enumC44898LAw == null || enumC44898LAw.ordinal() != 0) {
                    throw C18N.A16();
                }
                C40290J8l c40290J8l = (C40290J8l) C273418w.A0D(this.A05);
                FbUserSession fbUserSession = this.A08;
                C273418w.A0G(c40290J8l.A02);
                boolean zA00 = C8BV.A00(fbUserSession);
                if (effectItem.A02(zA00) == null) {
                    throw AnonymousClass001.A0L("The effect is not a mask.");
                }
                String str2 = ((BaseItem) effectItem).A09;
                C24750yX.A0F(str2);
                synchronized (c40290J8l) {
                    try {
                        Map map = c40290J8l.A05;
                        obj = map.containsKey(str2) ? map.get(str2) : null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (obj == null || obj == EnumC39817IvO.A02) {
                    ImmutableList immutableListA02 = effectItem.A02(false);
                    if (immutableListA02 == null || immutableListA02.isEmpty()) {
                        enumC39817IvO = EnumC39817IvO.A06;
                    } else {
                        SettableFuture settableFutureA0f = C18N.A0f();
                        ((MY6) C273418w.A0D(c40290J8l.A01)).A00(new NiA(effectItem, settableFutureA0f, zA00));
                        try {
                            Object obj2 = settableFutureA0f.get();
                            C24750yX.A0F(obj2);
                            enumC39817IvO = (EnumC39817IvO) obj2;
                        } catch (InterruptedException | ExecutionException unused) {
                            enumC39817IvO = EnumC39817IvO.A06;
                        }
                    }
                } else {
                    enumC39817IvO = (EnumC39817IvO) obj;
                }
                if (enumC39817IvO == enumC39817IvO2) {
                    LinkedBlockingQueue linkedBlockingQueue = this.A07;
                    if (!(linkedBlockingQueue instanceof Collection) || !linkedBlockingQueue.isEmpty()) {
                        Iterator it = linkedBlockingQueue.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (((C200499ei) it.next()).A02 == effectItem) {
                                enumC39817IvO = EnumC39817IvO.A05;
                                break;
                            }
                        }
                    }
                }
            }
        }
        return enumC39817IvO;
    }

    public final void A03(TextView textView) {
        ((MY6) C273418w.A0D(((C40290J8l) C273418w.A0D(this.A05)).A01)).A00(new A96(textView));
    }

    public final void A04(InterfaceC44080Kql interfaceC44080Kql, C53710QYr c53710QYr, C9YP c9yp, InterfaceC22104Afm interfaceC22104Afm, EffectItem effectItem, String str) {
        NjK njK;
        C48c c48cA0A = C273418w.A0A(this.A04);
        c48cA0A.CkB(K57.A0E, C273418w.A00(this.A02));
        c48cA0A.commit();
        C273418w.A0G(this.A03);
        ImmutableList immutableListA02 = effectItem.A02(C8BV.A00(this.A08));
        boolean z = effectItem.A0n;
        if (z || !(immutableListA02 == null || immutableListA02.isEmpty())) {
            if (effectItem.A0D == null) {
                if (immutableListA02 == null || immutableListA02.isEmpty()) {
                    return;
                }
                ((C40290J8l) C273418w.A0D(this.A05)).A00(interfaceC44080Kql, new A97(c53710QYr, c9yp, interfaceC22104Afm, this, effectItem, str), immutableListA02, str, z);
                return;
            }
            C48015Ms7 c48015Ms7 = ((C40290J8l) C273418w.A0D(this.A05)).A06;
            if (c48015Ms7 == null || (njK = c48015Ms7.A01) == null) {
                throw AnonymousClass001.A0P("CameraCoreEffectManager should have been initialized.");
            }
            C209529xi c209529xiA00 = A00(new Ni9(njK), c53710QYr, c9yp, this, effectItem, str);
            if (c209529xiA00 != null) {
                interfaceC22104Afm.C2Z(effectItem, c209529xiA00);
            } else {
                interfaceC22104Afm.C2X("MsqrdConfig is not created.");
            }
        }
    }

    public final boolean A05(InterfaceC44080Kql interfaceC44080Kql, InterfaceC22103Afl interfaceC22103Afl, EffectItem effectItem, String str, boolean z) {
        int iOrdinal = A02(effectItem).ordinal();
        if (iOrdinal == 4) {
            ((C40290J8l) C273418w.A0D(this.A05)).A01(new ACQ(interfaceC44080Kql, interfaceC22103Afl, this, effectItem, str, z));
            return false;
        }
        if (iOrdinal != 0) {
            if (iOrdinal == 3) {
                AbstractC93754aD.A0I(this.A06).post(new RunnableC21567ARr(interfaceC22103Afl, effectItem));
            }
            return false;
        }
        if (effectItem == null) {
            throw AnonymousClass001.A0O();
        }
        C200499ei c200499ei = new C200499ei();
        c200499ei.A02 = effectItem;
        c200499ei.A01 = interfaceC22103Afl;
        c200499ei.A00 = interfaceC44080Kql;
        c200499ei.A03 = str;
        c200499ei.A04 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LinkedBlockingQueue linkedBlockingQueue = this.A07;
        linkedBlockingQueue.add(c200499ei);
        if (linkedBlockingQueue.size() == 1) {
            A01(this);
        }
        return true;
    }
}
