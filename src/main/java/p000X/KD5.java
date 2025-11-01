package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.montage.model.art.EffectMetaData;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.stickers.model.Sticker;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KD5 implements InterfaceC36407HRh {
    public int A00;
    public long A01;
    public Context A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C40903JXg A08;
    public QMT A09;
    public InterfaceC44283Ku4 A0A;
    public InterfaceC44283Ku4 A0B;
    public EffectItem A0C;
    public EffectItem A0D;
    public EffectItem A0E;
    public CompositionInfo A0F;
    public CompositionInfo A0G;
    public CompositionInfo A0H;

    public static final void A00(FbUserSession fbUserSession, C9YP c9yp, KD5 kd5, EffectItem effectItem, int i, boolean z) {
        EnumC44898LAw enumC44898LAw = effectItem.A0G;
        if (enumC44898LAw == null || enumC44898LAw.ordinal() != 0) {
            throw C18N.A16();
        }
        ((AbstractC36549HYc) AbstractC29061Hl.A04(kd5.A02, fbUserSession, 114903)).A01(c9yp, new C42555KCb(fbUserSession, kd5, i, z), effectItem, i == 1 ? AbstractC93724aA.A00(412) : null);
        if (i != 0 || kd5.A0E == null) {
            return;
        }
        kd5.A01 = SystemClock.elapsedRealtime();
    }

    public static final void A01(FbUserSession fbUserSession, EnumC39817IvO enumC39817IvO, KD5 kd5, CompositionInfo compositionInfo, EffectItem effectItem, int i, boolean z) {
        EffectItem effectItem2 = effectItem;
        if (enumC39817IvO != null) {
            int iOrdinal = enumC39817IvO.ordinal();
            if (iOrdinal == 4) {
                C42558KCe c42558KCe = new C42558KCe(kd5, compositionInfo, effectItem, i, z);
                if (i == 1) {
                    kd5.A0A = c42558KCe;
                } else {
                    kd5.A0B = c42558KCe;
                }
                ((AbstractC36549HYc) AbstractC29061Hl.A04(kd5.A02, fbUserSession, 114903)).A03(c42558KCe);
                return;
            }
            if (iOrdinal == 3) {
                if (((BaseItem) effectItem).A07 != null) {
                    EffectMetaData effectMetaData = effectItem.A0H;
                    Uri uri = null;
                    Sticker sticker = null;
                    if (effectMetaData != null) {
                        sticker = effectMetaData.A01;
                        uri = effectMetaData.A00;
                    }
                    EffectMetaData effectMetaData2 = new EffectMetaData();
                    effectMetaData2.A01 = sticker;
                    effectMetaData2.A00 = uri;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C44896LAu c44896LAu = new C44896LAu(effectItem);
                    c44896LAu.A0K = effectMetaData2;
                    effectItem2 = new EffectItem(c44896LAu);
                }
                C9YP c9yp = kd5.A00 == i ? C9YP.USER_INTERACTION : C9YP.SYSTEM;
                kd5.A00 = i;
                if (i == 1) {
                    if (z) {
                        A03(fbUserSession, kd5);
                        kd5.A0D = effectItem2;
                        kd5.A0G = compositionInfo;
                    } else {
                        A02(fbUserSession, kd5);
                        kd5.A0C = effectItem2;
                        kd5.A0F = compositionInfo;
                    }
                    kd5.A0A = null;
                } else {
                    A04(fbUserSession, kd5);
                    kd5.A0E = effectItem2;
                    kd5.A0H = compositionInfo;
                    kd5.A0B = null;
                }
                A00(fbUserSession, c9yp, kd5, effectItem2, i, z);
                kd5.A09.A00.A0T();
            }
        }
    }

    public static final void A02(FbUserSession fbUserSession, KD5 kd5) {
        EffectItem effectItem = kd5.A0C;
        if (effectItem != null) {
            effectItem.A01();
            EnumC44898LAw enumC44898LAw = effectItem.A0G;
            C24750yX.A0C(enumC44898LAw);
            if (enumC44898LAw.ordinal() != 0) {
                throw C18N.A16();
            }
            kd5.A09.A00(null, null, 1);
            String str = ((BaseItem) effectItem).A09;
            if (str != null) {
                ((AbstractC36549HYc) AbstractC29061Hl.A04(kd5.A02, fbUserSession, 114903)).A04(str);
            }
            kd5.A0C = null;
            kd5.A0F = null;
        }
    }

    public static final void A03(FbUserSession fbUserSession, KD5 kd5) {
        EffectItem effectItem = kd5.A0D;
        if (effectItem != null) {
            effectItem.A01();
            EnumC44898LAw enumC44898LAw = effectItem.A0G;
            C24750yX.A0C(enumC44898LAw);
            if (enumC44898LAw.ordinal() != 0) {
                throw C18N.A16();
            }
            C42349K4c c42349K4c = kd5.A09.A00;
            CallerContext callerContext = C42349K4c.A1j;
            C53779Qay c53779Qay = c42349K4c.A1I;
            if (c53779Qay != null) {
                c53779Qay.A06(null, null);
                C53779Qay c53779Qay2 = c42349K4c.A1I;
                C42349K4c.A0Q(c42349K4c, c53779Qay2.A0B, c53779Qay2.A0D);
            }
            String str = ((BaseItem) effectItem).A09;
            if (str != null) {
                ((AbstractC36549HYc) AbstractC29061Hl.A04(kd5.A02, fbUserSession, 114903)).A04(str);
            }
            kd5.A0D = null;
            kd5.A0G = null;
        }
    }

    public static final void A04(FbUserSession fbUserSession, KD5 kd5) {
        EffectItem effectItem = kd5.A0E;
        if (effectItem != null) {
            EnumC44898LAw enumC44898LAw = effectItem.A0G;
            long jA01 = effectItem.A01();
            kd5.A0E = null;
            kd5.A0H = null;
            C24750yX.A0F(enumC44898LAw);
            if (enumC44898LAw.ordinal() != 0) {
                throw C18N.A16();
            }
            kd5.A09.A00(null, null, 0);
            A05(fbUserSession, kd5, jA01);
        }
    }

    public static final void A05(FbUserSession fbUserSession, KD5 kd5, long j) {
        AbstractC36549HYc abstractC36549HYc = (AbstractC36549HYc) AbstractC29061Hl.A04(kd5.A02, fbUserSession, 114903);
        String strValueOf = String.valueOf(j);
        abstractC36549HYc.A04(strValueOf);
        QMT qmt = kd5.A09;
        double dA00 = AbstractC36437HSs.A00(SystemClock.elapsedRealtime() - kd5.A01);
        C42349K4c c42349K4c = qmt.A00;
        CallerContext callerContext = C42349K4c.A1j;
        if (c42349K4c.A0p.get() == C02P.A0j) {
            C1079354x c1079354x = (C1079354x) c42349K4c.A0d.get();
            String str = ((JWB) c42349K4c.A0b.get()).A01;
            HashMap mapA0w = AnonymousClass001.A0w();
            String strA00 = ECE.A00(27);
            mapA0w.put(strA00, str);
            mapA0w.put("filter_identifier", strValueOf);
            mapA0w.put(TraceFieldType.Duration, String.valueOf(dA00));
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c1079354x.A00), "talk_time_spent_on_filter");
            if (c62112rgA0A.isSampled()) {
                String str2 = (String) mapA0w.get(strA00);
                c62112rgA0A.A7f(strA00, str2 != null ? str2 : "");
                String str3 = ConstantsKt.CAMERA_ID_FRONT;
                String str4 = ConstantsKt.CAMERA_ID_FRONT;
                String str5 = (String) mapA0w.get(TraceFieldType.Duration);
                if (str5 != null) {
                    str4 = str5;
                }
                c62112rgA0A.A5g(TraceFieldType.Duration, Double.valueOf(Double.parseDouble(str4)));
                String str6 = (String) mapA0w.get("filter_identifier");
                if (str6 != null) {
                    str3 = str6;
                }
                c62112rgA0A.A6X("filter_identifier", C18O.A0c(str3));
                c62112rgA0A.A7f(C18M.A00(532), "");
                c62112rgA0A.A7f(C18M.A00(533), "");
                c62112rgA0A.A7f("pigeon_reserved_keyword_module", "messaging_montage");
                c62112rgA0A.Beo();
            }
        }
    }

    @Override // p000X.InterfaceC36407HRh
    public void A95(CompositionInfo compositionInfo, EffectItem effectItem, int i, boolean z) {
        ListenableFuture listenableFutureA00 = Kb3.A00(ECH.A0p(this.A04), effectItem, this, 8);
        C273418w.A0J(this.A06, new KJO(this, compositionInfo, effectItem, i, z), listenableFutureA00);
    }

    @Override // p000X.InterfaceC36407HRh
    public Map AZY() {
        String str;
        String str2;
        HashMap mapA0w = AnonymousClass001.A0w();
        EffectItem effectItem = this.A0C;
        if (effectItem == null) {
            effectItem = this.A0E;
        }
        EffectItem effectItem2 = this.A0D;
        if (effectItem != null && (str2 = ((BaseItem) effectItem).A09) != null) {
            EnumC44898LAw enumC44898LAw = effectItem.A0G;
            mapA0w.put(str2, (enumC44898LAw == null || enumC44898LAw.ordinal() != 0) ? null : EnumC32505FMz.MASK_EFFECT.name);
        }
        if (effectItem2 != null && (str = ((BaseItem) effectItem2).A09) != null) {
            EnumC44898LAw enumC44898LAw2 = effectItem2.A0G;
            mapA0w.put(str, (enumC44898LAw2 == null || enumC44898LAw2.ordinal() != 0) ? null : EnumC32505FMz.MASK_EFFECT.name);
        }
        return mapA0w;
    }

    @Override // p000X.InterfaceC36407HRh
    public ImmutableList Al7() {
        ImmutableList.Builder builder = ImmutableList.builder();
        CompositionInfo compositionInfo = this.A0H;
        if (compositionInfo != null) {
            builder.add((Object) compositionInfo);
        }
        CompositionInfo compositionInfo2 = this.A0F;
        if (compositionInfo2 != null) {
            builder.add((Object) compositionInfo2);
        }
        CompositionInfo compositionInfo3 = this.A0G;
        if (compositionInfo3 != null) {
            builder.add((Object) compositionInfo3);
        }
        return C1C4.A01(builder);
    }

    @Override // p000X.InterfaceC36407HRh
    public boolean BWd() {
        return (this.A0E == null && this.A0B == null) ? false : true;
    }

    @Override // p000X.InterfaceC36407HRh
    public boolean Ba8() {
        return (this.A0C == null && this.A0D == null) ? false : true;
    }
}
