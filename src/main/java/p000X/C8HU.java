package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.rtcactivity.interfaces.DataSender;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.8HU */
/* loaded from: classes5.dex */
public final class C8HU implements C4H3 {
    public EffectItem A00;
    public EffectItem A01;
    public EffectItem A02;
    public EffectItem A03;
    public EffectItem A04;
    public EffectItem A05;
    public EffectItem A06;
    public InterfaceC22267Ain A07;
    public Integer A08;
    public Integer A09;
    public JSONObject A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public final FbUserSession A0E;
    public final InterfaceC22093Afb A0F;
    public final InterfaceC22094Afc A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final InterfaceC21963AdM A0P;
    public final Map A0Q;
    public final Map A0R;
    public final Set A0S;
    public final C0K4 A0T;
    public final C8HX A0U;

    public C8HU(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0E = fbUserSession;
        this.A0N = C273518x.A00(16421);
        this.A0K = C273518x.A00(83171);
        this.A0J = C273318u.A00(66851);
        this.A0O = C273318u.A00(16396);
        this.A0I = C273318u.A00(66978);
        this.A0M = C273318u.A00(69082);
        this.A0L = C273318u.A00(67102);
        this.A0H = C273318u.A00(67101);
        this.A0R = new LinkedHashMap();
        this.A0Q = new LinkedHashMap();
        this.A0S = new CopyOnWriteArraySet();
        this.A0T = AnonymousClass016.A00(C0RG.A0C, new C186568qF(this, 11));
        this.A0F = new InterfaceC22093Afb() { // from class: X.8HV
            @Override // p000X.InterfaceC22093Afb
            public void C1X(EffectItem effectItem) {
                C8HU c8hu = this.A00;
                EffectItem effectItem2 = c8hu.A02;
                if (effectItem2 == null || effectItem2.A01() != effectItem.A01()) {
                    return;
                }
                C8HY c8hy = (C8HY) AbstractC29061Hl.A06(c8hu.A0E, 67687);
                C186998qy c186998qyA00 = C186998qy.A00(effectItem);
                c186998qyA00.A02 = c8hu.A09;
                c8hy.A02(new A26(c186998qyA00));
            }

            @Override // p000X.InterfaceC22093Afb
            public void C1c(EffectItem effectItem) {
            }
        };
        this.A0P = new InterfaceC21963AdM() { // from class: X.8HW
            @Override // p000X.InterfaceC21963AdM
            public void C1Y(InterfaceC22267Ain interfaceC22267Ain) {
                C8HU c8hu = this.A00;
                InterfaceC22267Ain interfaceC22267Ain2 = c8hu.A07;
                if (interfaceC22267Ain2 == null || ((AD4) interfaceC22267Ain).A02 != ((AD4) interfaceC22267Ain2).A02) {
                    return;
                }
                InterfaceC22260Aig interfaceC22260AigA00 = C8QT.A00(((C8HY) AbstractC29061Hl.A06(c8hu.A0E, 67687)).A02);
                if (interfaceC22260AigA00 != null) {
                    interfaceC22260AigA00.CwX(interfaceC22267Ain);
                }
                c8hu.A07 = null;
            }
        };
        this.A0G = new C191378za(this, 1);
        this.A0U = new C8HX(this);
    }

    public static final C175608Hp A00(C8HU c8hu) {
        return (C175608Hp) AbstractC29061Hl.A06(c8hu.A0E, 67694);
    }

    public static final void A01(C8HU c8hu, EffectItem effectItem) {
        ((C8HY) AbstractC29061Hl.A06(c8hu.A0E, 67687)).A02(new A26(C186998qy.A00(effectItem)));
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C8HU c8hu, EffectItem effectItem, EffectItem effectItem2, String str, String str2) {
        int i;
        String str3;
        FbUserSession fbUserSession = c8hu.A0E;
        if (((C40531pn) ((C49W) AbstractC29061Hl.A06(fbUserSession, 65713))).A0N) {
            C273418w.A0G(c8hu.A0H);
            return;
        }
        if (effectItem2 != null) {
            i = effectItem2.A04() ? 2 : 0;
        }
        C205409oo c205409oo = (C205409oo) C273418w.A0D(c8hu.A0I);
        String str4 = effectItem != null ? ((BaseItem) effectItem).A09 : null;
        if (str4 == null) {
            str4 = "";
        }
        if (effectItem2 == null || (str3 = ((BaseItem) effectItem2).A09) == null) {
            str3 = "";
        }
        try {
            String strA03 = C24750yX.A03(AnonymousClass001.A15().put("effect_id", str3).put("m_u", i).put("previous_effect_id", str4).put("user_id", str2));
            Charset charsetForName = Charset.forName("UTF-8");
            C24750yX.A0C(charsetForName);
            byte[] bytes = strA03.getBytes(charsetForName);
            C24750yX.A0C(bytes);
            ((DataSender) AbstractC29061Hl.A06(fbUserSession, 66893)).sendDataMessageToPeersTransacted(str, bytes);
        } catch (JSONException unused) {
            ((C35261ff) C273418w.A0D(c205409oo.A00)).A01("rtc_android_peer_effect_json_encode_error");
        }
    }

    public int A03(C8I3 c8i3) {
        ImmutableList immutableListA00;
        C24750yX.A0G(c8i3, 0);
        switch (c8i3.ordinal()) {
            case 1:
                immutableListA00 = A00(this).A08;
                break;
            case 2:
            case 6:
            case 7:
            case 10:
            case 11:
            default:
                immutableListA00 = ImmutableList.m410of();
                break;
            case 3:
                immutableListA00 = A00(this).A0A;
                break;
            case 4:
                immutableListA00 = ((C175558Hj) AbstractC29061Hl.A06(this.A0E, 66438)).A00();
                break;
            case 5:
                immutableListA00 = A00(this).A05;
                break;
            case 8:
                return ((A2B) C273418w.A0D(((C8I7) AbstractC29061Hl.A06(this.A0E, 66475)).A0G)).A0C.size();
            case 9:
                immutableListA00 = A00(this).A04;
                break;
            case 12:
                immutableListA00 = A00(this).A07;
                break;
            case 13:
                immutableListA00 = A00(this).A0D;
                break;
            case 14:
                immutableListA00 = A00(this).A06;
                break;
        }
        if (!((C8I7) AbstractC29061Hl.A06(this.A0E, 66475)).A0G()) {
            return immutableListA00.size();
        }
        C4GG c4ggA0e = C18N.A0e(immutableListA00);
        int i = 0;
        while (c4ggA0e.hasNext()) {
            EffectItem effectItem = (EffectItem) c4ggA0e.next();
            if (!effectItem.A0w && !effectItem.A0v) {
                i++;
            }
        }
        return i;
    }

    public EffectItem A04(String str) {
        if (str != null && str.length() != 0) {
            C4GG c4ggA0e = C18N.A0e(A05());
            while (c4ggA0e.hasNext()) {
                EffectItem effectItem = (EffectItem) c4ggA0e.next();
                if (str.equals(((BaseItem) effectItem).A09)) {
                    return effectItem;
                }
            }
        }
        return null;
    }

    @NeverInline
    public ImmutableList A05() {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        builder.addAll(A06());
        builder.addAll(A00(this).A0D);
        builder.addAll(A00(this).A06);
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    public ImmutableList A06() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(((C175558Hj) AbstractC29061Hl.A06(this.A0E, 66438)).A00());
        arrayList.addAll(A00(this).A0A);
        arrayList.addAll(A00(this).A08);
        arrayList.addAll(A00(this).A05);
        arrayList.addAll(A00(this).A07);
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList);
        C24750yX.A0C(immutableListCopyOf);
        return immutableListCopyOf;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList A07(C8I3 c8i3) {
        ImmutableList immutableListM410of;
        if (c8i3 != null) {
            switch (c8i3) {
                case REACTION:
                    immutableListM410of = A00(this).A0B;
                    break;
                case FILTERS:
                    immutableListM410of = A00(this).A08;
                    break;
                case TOUCH_UP:
                    EffectItem effectItem = A00(this).A02;
                    if (effectItem == null) {
                        immutableListM410of = ImmutableList.m410of();
                        break;
                    } else {
                        immutableListM410of = ImmutableList.m411of((Object) effectItem);
                        break;
                    }
                case EFFECT:
                    immutableListM410of = A00(this).A0A;
                    break;
                case INTERACTIVE:
                    immutableListM410of = ((C175558Hj) AbstractC29061Hl.A06(this.A0E, 66438)).A00();
                    break;
                case BACKGROUND:
                    immutableListM410of = A00(this).A05;
                    break;
                case AVATAR_SDK_PRESETS:
                    immutableListM410of = A00(this).A04;
                    break;
                case EVENT:
                    immutableListM410of = A00(this).A07;
                    break;
                case THIRD_PARTY:
                    immutableListM410of = A00(this).A0D;
                    break;
                case MULTIPEER:
                    immutableListM410of = A00(this).A06;
                    break;
            }
        }
        return C18N.A0d(immutableListM410of);
    }

    public void A08() {
        Iterator it = this.A0S.iterator();
        while (it.hasNext()) {
            ((AbstractC1919993c) it.next()).A02();
        }
    }

    public void A09(AbstractC1919993c abstractC1919993c) {
        C24750yX.A0G(abstractC1919993c, 0);
        Set set = this.A0S;
        if (set.add(abstractC1919993c) && set.size() == 1) {
            FbUserSession fbUserSession = this.A0E;
            C8HY c8hy = (C8HY) AbstractC29061Hl.A06(fbUserSession, 67687);
            ((C175468Ha) AbstractC29061Hl.A06(c8hy.A00, 66472)).A04(c8hy.A01);
            C175478Hb c175478Hb = (C175478Hb) AbstractC29061Hl.A06(fbUserSession, 67688);
            ((InterfaceC89804Gu) c175478Hb.A09.A00.get()).A6Q(c175478Hb.A0L);
            ((C40561pr) c175478Hb.A07.A00.get()).A03(c175478Hb.A0J, C18170lm.A00);
            ((C8BY) c175478Hb.A0G.A00.get()).A0i(c175478Hb.A0K, null);
            C175488Hc c175488Hc = (C175488Hc) c175478Hb.A0I.A00.get();
            InterfaceC22094Afc interfaceC22094Afc = c175478Hb.A06;
            C24750yX.A0G(interfaceC22094Afc, 0);
            c175488Hc.A0X.add(interfaceC22094Afc);
            ImmutableList immutableListM410of = c175478Hb.A01;
            if (immutableListM410of == null) {
                C175478Hb.A00(c175478Hb, immutableListM410of);
                immutableListM410of = ImmutableList.m410of();
            }
            C175478Hb.A00(c175478Hb, immutableListM410of);
            C175478Hb c175478Hb2 = (C175478Hb) AbstractC29061Hl.A06(fbUserSession, 67688);
            C8HX c8hx = this.A0U;
            C24750yX.A0G(c8hx, 0);
            c175478Hb2.A0M.add(c8hx);
            this.A0J.A00.get();
            if (C175538Hh.A01(fbUserSession)) {
                C175548Hi c175548Hi = (C175548Hi) this.A0K.A00.get();
                Object value = this.A0T.getValue();
                C24750yX.A0G(value, 0);
                c175548Hi.A03.add(value);
            }
        }
    }

    public void A0A(AbstractC1919993c abstractC1919993c) {
        C24750yX.A0G(abstractC1919993c, 0);
        Set set = this.A0S;
        if (set.remove(abstractC1919993c) && set.isEmpty()) {
            FbUserSession fbUserSession = this.A0E;
            C8HY c8hy = (C8HY) AbstractC29061Hl.A06(fbUserSession, 67687);
            ((C175468Ha) AbstractC29061Hl.A06(c8hy.A00, 66472)).A05(c8hy.A01);
            C175478Hb c175478Hb = (C175478Hb) AbstractC29061Hl.A06(fbUserSession, 67688);
            C8HX c8hx = this.A0U;
            C24750yX.A0G(c8hx, 0);
            c175478Hb.A0M.remove(c8hx);
            ((C175478Hb) AbstractC29061Hl.A06(fbUserSession, 67688)).A01();
            C273418w.A0G(this.A0J);
            if (C175538Hh.A01(fbUserSession)) {
                C175548Hi c175548Hi = (C175548Hi) C273418w.A0D(this.A0K);
                Object value = this.A0T.getValue();
                C24750yX.A0G(value, 0);
                c175548Hi.A03.remove(value);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0B(EffectItem effectItem, boolean z) {
        C8I3 c8i3;
        int iOrdinal;
        if (A04(((BaseItem) effectItem).A09) == null) {
            C92Q c92q = C92Q.A01;
            if (AbstractC202069iL.A00(effectItem)) {
                return;
            }
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            builderA0x.add((Object) effectItem);
            if (z || (c8i3 = ((BaseItem) effectItem).A04) == null || (iOrdinal = c8i3.ordinal()) == 3) {
                builderA0x.addAll(A00(this).A0D);
                C175608Hp c175608HpA00 = A00(this);
                ImmutableList immutableListBuild = builderA0x.build();
                C24750yX.A0G(immutableListBuild, 0);
                c175608HpA00.A0D = immutableListBuild;
            } else if (iOrdinal == 5) {
                builderA0x.addAll(A00(this).A05);
                C175608Hp c175608HpA002 = A00(this);
                ImmutableList immutableListBuild2 = builderA0x.build();
                C24750yX.A0G(immutableListBuild2, 0);
                c175608HpA002.A05 = immutableListBuild2;
            } else if (iOrdinal != 13 && iOrdinal == 14) {
                if (A00(this).A06.size() > 0) {
                    builderA0x.addAll(A00(this).A06);
                    A00(this).A01(builderA0x.build());
                }
            }
            A08();
        }
    }

    public boolean A0C() {
        C92Q c92q = C92Q.A01;
        EffectItem effectItem = this.A00;
        return (effectItem == null || AbstractC202069iL.A00(effectItem)) ? false : true;
    }

    public boolean A0D() {
        C92Q c92q = C92Q.A01;
        EffectItem effectItem = this.A01;
        return (effectItem == null || AbstractC202069iL.A00(effectItem)) ? false : true;
    }

    public boolean A0E() {
        C92Q c92q = C92Q.A01;
        EffectItem effectItem = this.A06;
        return (effectItem == null || AbstractC202069iL.A00(effectItem)) ? false : true;
    }

    @Override // p000X.C4H3
    public void AG0() {
        if (C18N.A1X(C1CO.A08(), 36323887043072843L)) {
            FbUserSession fbUserSession = this.A0E;
            C8HY c8hy = (C8HY) AbstractC29061Hl.A06(fbUserSession, 67687);
            ((C175468Ha) AbstractC29061Hl.A06(c8hy.A00, 66472)).A05(c8hy.A01);
            ((C175478Hb) AbstractC29061Hl.A06(fbUserSession, 67688)).A01();
        }
    }
}
