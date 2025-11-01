package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.call.gen.ParticipantMediaState;
import com.facebook.rsys.reactions.gen.EmojiModel;
import com.facebook.rsys.reactions.gen.EmojiReactionsModel;
import com.facebook.rsys.reactions.gen.EmojiReactionsParticipantModel;
import com.facebook.rtc.views.omnigrid.GridItemSize;
import com.facebook.user.model.UserKey;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* renamed from: X.8Kb */
/* loaded from: classes5.dex */
public final class C176128Kb extends AbstractC191338zW {
    public int A00;
    public GestureDetector A01;
    public TGW A02;
    public InterfaceC22199AhX A03;
    public boolean A04;
    public boolean A05;
    public final Context A06;
    public final FbUserSession A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final C273418w A0P;
    public final C273418w A0Q;
    public final C273418w A0R;
    public final C273418w A0S;
    public final C273418w A0T;
    public final C273418w A0U;
    public final C273418w A0V;
    public final C273418w A0W;
    public final C273418w A0X;
    public final AbstractC190188xX A0Y;
    public final InterfaceC22109Afr A0Z;
    public final AbstractC190198xY A0a;
    public final C98J A0b;
    public final C98I A0c;
    public final C98K A0d;
    public final C98H A0e;
    public final C98E A0f;
    public final InterfaceC21971AdU A0g;
    public final C188478uY A0h;
    public final AbstractC191298zS A0i;
    public final C4H8 A0j;
    public final C0K4 A0k;
    public final C0K4 A0l;
    public final C0K4 A0m;
    public final C0K4 A0n;
    public final C273418w A0o;
    public final C273418w A0p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C176128Kb(Context context, FbUserSession fbUserSession, String str, int i) {
        super(str);
        C24750yX.A0G(fbUserSession, 3);
        C24750yX.A0G(context, 4);
        this.A07 = fbUserSession;
        this.A06 = context;
        this.A0B = AbstractC29061Hl.A00(context, fbUserSession, 65714);
        this.A0J = AbstractC29061Hl.A00(context, fbUserSession, 68192);
        this.A0O = C273318u.A01(context, 69061);
        this.A0n = AnonymousClass016.A01(new C186548qD(this, 42));
        this.A0S = C273318u.A01(context, 67007);
        this.A0N = C273318u.A01(context, 164099);
        this.A0k = AnonymousClass016.A01(new C186548qD(this, 40));
        Integer num = C0RG.A0C;
        this.A0m = AnonymousClass016.A00(num, new C186828qg(str, this, 2));
        this.A0K = C273318u.A01(context, 66272);
        this.A0Q = C273518x.A00(66667);
        this.A0V = C273518x.A00(65663);
        this.A0l = AnonymousClass016.A00(num, new C186548qD(this, 41));
        this.A0W = AbstractC29061Hl.A00(context, fbUserSession, 66469);
        this.A0E = AbstractC29061Hl.A00(context, fbUserSession, 66075);
        this.A08 = AbstractC29061Hl.A00(context, fbUserSession, 66071);
        this.A0p = AbstractC29061Hl.A00(context, fbUserSession, 66477);
        this.A0H = C27791Ba.A00(context, 67472);
        this.A0U = AbstractC29061Hl.A00(context, fbUserSession, 66444);
        this.A0R = AbstractC29061Hl.A00(context, fbUserSession, 68177);
        this.A0I = C273318u.A01(context, 66848);
        this.A0D = AbstractC29061Hl.A00(context, fbUserSession, 66018);
        this.A0M = AbstractC29061Hl.A00(context, fbUserSession, 67457);
        this.A0X = AbstractC29061Hl.A00(context, fbUserSession, 68187);
        this.A0T = AbstractC29061Hl.A00(context, fbUserSession, 65971);
        this.A0L = AbstractC29061Hl.A00(context, fbUserSession, 66074);
        this.A0o = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        this.A0A = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        this.A0P = AbstractC29061Hl.A00(context, fbUserSession, 66483);
        this.A0G = C273518x.A00(82058);
        this.A0C = AbstractC29061Hl.A00(context, fbUserSession, 100573);
        this.A0F = C273318u.A00(66851);
        this.A09 = C273518x.A00(16424);
        this.A0f = new C98E(context, fbUserSession, new C187988su(this, 4), new C187308rY(this, 3), i);
        this.A0g = new InterfaceC21971AdU() { // from class: X.98G
            @Override // p000X.InterfaceC21971AdU
            public final void CcQ() {
                C176128Kb c176128Kb = this.A00;
                C273418w.A0G(c176128Kb.A0I);
                C189568wO c189568wO = (C189568wO) C273418w.A0D(c176128Kb.A0M);
                C189568wO.A00();
                if (AbstractC165607oQ.A0y(c189568wO.A00).size() == 1) {
                    c176128Kb.A0e();
                }
            }
        };
        this.A0h = new C188478uY(this, 17);
        this.A0i = new C191408zd(this, 15);
        this.A0j = new C187788sY(this, 10);
        this.A0d = new C98K(this);
        this.A0Y = new C1916691h(this, 8);
        this.A0a = new C1916391e(this, 7);
        this.A0b = new C98J(this);
        this.A0e = new C98H(this);
        this.A0Z = new InterfaceC22109Afr() { // from class: X.98F
            @Override // p000X.InterfaceC22109Afr
            public void AP2() {
                C176128Kb c176128Kb = this.A00;
                c176128Kb.A0f.A08 = false;
                C176128Kb.A0A(c176128Kb);
            }

            @Override // p000X.InterfaceC22109Afr
            public void BSC() {
                C176128Kb c176128Kb = this.A00;
                C98D c98dA03 = C176128Kb.A03(c176128Kb);
                c98dA03.A05 = null;
                C186858qj.A00(c98dA03, c176128Kb);
                C176128Kb.A0A(c176128Kb);
            }
        };
        this.A0c = new C98I(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int A00() {
        boolean z;
        int i = ((C8HQ) A02(this)).A02;
        if (((C8J7) this.A08.A00.get()).A07 == C0RG.A00) {
            C98E c98e = this.A0f;
            UserKey userKey = c98e.A06;
            if (userKey == null || userKey.f3830id == null) {
                z = false;
                boolean z2 = c98e.A04 == 1;
                if (z && z2) {
                    if (((C8HQ) A02(this)).A02 != 1) {
                        C8Pz c8Pz = (C8Pz) ((InterfaceC22282Aj2) C273418w.A0D(this.A0U));
                        if (!c8Pz.A03) {
                            C8Pz.A00(c8Pz).A04(c8Pz.A04, "screen_share_expand_button_impression", "SCREEN_SHARING");
                            c8Pz.A03 = true;
                        }
                        return 1;
                    }
                    if (i == 2) {
                        return 2;
                    }
                }
            } else {
                C80023nd c80023nd = (C80023nd) ((AbstractC191338zW) this).A00.AqB().invoke();
                UserKey userKey2 = c98e.A06;
                if (userKey2 == null) {
                    throw AnonymousClass001.A0O();
                }
                String str = userKey2.f3830id;
                C24750yX.A0C(str);
                z = true;
                if (!C8JG.A01(c80023nd, str)) {
                }
                if (c98e.A04 == 1) {
                }
                if (z) {
                    if (((C8HQ) A02(this)).A02 != 1) {
                    }
                }
            }
        }
        return 0;
    }

    public static final int A01(C176128Kb c176128Kb, int i) {
        Resources resources;
        int i2;
        if (c176128Kb.A0f.A04 != 2 || !C24750yX.areEqual(c176128Kb.A0d(), C93R.A00)) {
            resources = c176128Kb.A06.getResources();
            i2 = C01882._name_removed__res_0x7f19001b;
        } else {
            if (i != 2) {
                float f = ((C8HQ) A02(c176128Kb)).A00;
                int i3 = C01882._name_removed__res_0x7f19000a;
                if (f < 1.75f) {
                    i3 = C01882._name_removed__res_0x7f190004;
                }
                return (int) (c176128Kb.A06.getResources().getDimension(i3) / f);
            }
            resources = c176128Kb.A06.getResources();
            i2 = C01882._name_removed__res_0x7f19000a;
        }
        return resources.getDimensionPixelSize(i2);
    }

    @NeverInline
    public static final InterfaceC22287Aj7 A02(C176128Kb c176128Kb) {
        return (InterfaceC22287Aj7) c176128Kb.A0p.A00.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C98D A03(C176128Kb c176128Kb) {
        C98D c98d;
        boolean z;
        if (Optional.fromNullable(((C8r3) c176128Kb).A01).isPresent()) {
            C186858qj c186858qj = (C186858qj) Optional.fromNullable(((C8r3) c176128Kb).A01).get();
            c98d = new C98D();
            if (c186858qj == null) {
                C2N6.A06(c186858qj);
                throw C0RU.createAndThrow();
            }
            c98d.A08 = c186858qj.A08;
            c98d.A05 = c186858qj.A05;
            c98d.A00 = c186858qj.A00;
            c98d.A01 = c186858qj.A01;
            c98d.A06 = c186858qj.A06;
            c98d.A02 = c186858qj.A02;
            c98d.A0A = c186858qj.A0A;
            c98d.A0B = c186858qj.A0B;
            c98d.A0C = c186858qj.A0C;
            c98d.A0D = c186858qj.A0D;
            c98d.A0E = c186858qj.A0E;
            c98d.A0F = c186858qj.A0F;
            c98d.A0G = c186858qj.A0G;
            c98d.A07 = c186858qj.A07;
            c98d.A09 = c186858qj.A09;
            c98d.A03 = c186858qj.A03;
            c98d.A04 = c186858qj.A04;
            c98d.A0H = c186858qj.A0H;
            c98d.A0I = c186858qj.A0I;
            c98d.A0J = c186858qj.A0J;
            c98d.A0K = c186858qj.A0K;
            c98d.A0L = c186858qj.A0L;
            c98d.A0M = c186858qj.A0M;
            c98d.A0I = c176128Kb.A05;
        } else {
            Boolean boolA05 = A05(c176128Kb);
            c98d = new C98D();
            C98E c98e = c176128Kb.A0f;
            c98d.A0D = c98e.A07;
            UserKey userKey = c98e.A06;
            if (userKey == null) {
                throw AnonymousClass001.A0O();
            }
            c98d.A07 = userKey;
            c98d.A03 = c98e.A04;
            c98d.A0B = boolA05 != null ? boolA05.booleanValue() : false;
            c98d.A0I = c176128Kb.A05;
            c98d.A02 = c176128Kb.A00();
        }
        C80113nm c80113nm = ((AbstractC191338zW) c176128Kb).A00;
        if (AbstractC185248nT.A00((C80023nd) c80113nm.AqB().invoke()) instanceof C8CP) {
            z = false;
        } else {
            if (AbstractC189448wA.A00((C80023nd) c80113nm.AqB().invoke()).A01()) {
                C80023nd c80023ndA0u = AbstractC165607oQ.A0u(c80113nm);
                C24750yX.A0G(c80023ndA0u, 0);
                C189528wK c189528wKA00 = (C189528wK) c80023ndA0u.A00(C189528wK.class);
                if (c189528wKA00 == null) {
                    c189528wKA00 = C189528wK.A00();
                }
                if (c189528wKA00.A00 == C93O.A03) {
                }
            }
            z = true;
        }
        c98d.A0E = z;
        return c98d;
    }

    @NeverInline
    public static final C49W A04(C176128Kb c176128Kb) {
        return (C49W) c176128Kb.A0o.A00.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Boolean A05(C176128Kb c176128Kb) {
        boolean zEquals;
        boolean z;
        ParticipantMediaState participantMediaState;
        Set set;
        C98E c98e = c176128Kb.A0f;
        if (c98e.A07 || c98e.A06 == null) {
            return null;
        }
        UserKey userKey = c98e.A06;
        boolean z2 = false;
        if (userKey != null) {
            if (((Ff3) c176128Kb.A0C.A00.get()).A00()) {
                C189528wK c189528wK = (C189528wK) ((C80023nd) ((AbstractC191338zW) c176128Kb).A00.AqB().invoke()).A00(C189528wK.class);
                if (c189528wK == null || (set = c189528wK.A02) == null) {
                    zEquals = false;
                } else {
                    zEquals = true;
                    if (!set.contains(userKey.f3830id)) {
                    }
                }
            } else {
                Boolean bool = true;
                zEquals = bool.equals(((C8HQ) A02(c176128Kb)).A0E.get(userKey));
            }
            AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c176128Kb.A0R.A00.get()).A01();
            InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
            C24750yX.A0D(interfaceC881448s);
            CallModel callModel = (CallModel) abstractC186988qxA01.A05(interfaceC881448s);
            if (callModel != null) {
                String str = userKey.f3830id;
                C24750yX.A0C(str);
                CallParticipant callParticipantA03 = C8R2.A03(callModel, str);
                if (callParticipantA03 == null || (participantMediaState = callParticipantA03.mediaState) == null || !AbstractC185628o9.A01(participantMediaState)) {
                    z = false;
                    if ((!c98e.A07 || c98e.A04 != 3) && c176128Kb.A00 != 2 && !A04(c176128Kb).BZS() && !zEquals && z) {
                    }
                } else {
                    z = true;
                    if (callModel.inCallState == 0) {
                    }
                    z2 = !c98e.A07 ? true : true;
                }
            }
        }
        return Boolean.valueOf(z2);
    }

    public static final void A06(C176128Kb c176128Kb) {
        boolean z = false;
        boolean zA00 = C8JG.A00((C80023nd) ((AbstractC191338zW) c176128Kb).A00.AqB().invoke()).A00();
        C98E c98e = c176128Kb.A0f;
        if (c98e.A07) {
            C98D c98dA03 = A03(c176128Kb);
            if ((c98e.A07 || c98e.A04 != 3) && !zA00 && ((C40531pn) A04(c176128Kb)).A09 == C0RG.A00) {
                z = true;
            }
            c98dA03.A0B = z;
            c98dA03.A0F = zA00;
            c176128Kb.A0a(new C186858qj(c98dA03));
        }
    }

    @NeverInline
    public static final void A07(C176128Kb c176128Kb) {
        C98D c98dA03 = A03(c176128Kb);
        c98dA03.A02 = c176128Kb.A00();
        c176128Kb.A0a(new C186858qj(c98dA03));
    }

    public static final void A08(C176128Kb c176128Kb) {
        c176128Kb.A0i.A06(C0RG.A0N, ((C40531pn) A04(c176128Kb)).A09);
        C4H8 c4h8 = c176128Kb.A0j;
        c4h8.CJE();
        c4h8.CJG();
        c4h8.CJD();
        C176128Kb c176128Kb2 = c176128Kb.A0d.A00;
        A0D(c176128Kb2);
        A0E(c176128Kb2);
        c176128Kb.A0Y.A01();
        AbstractC190198xY abstractC190198xY = c176128Kb.A0a;
        abstractC190198xY.A00();
        A0C(c176128Kb.A0b.A00);
        A07(c176128Kb);
        abstractC190198xY.A03();
        A0G(c176128Kb);
        C98I c98i = c176128Kb.A0c;
        c176128Kb.A0l.getValue();
        A0A(c98i.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A09(C176128Kb c176128Kb) {
        UserKey userKey = c176128Kb.A0f.A06;
        if (userKey != null) {
            InterfaceC22287Aj7 interfaceC22287Aj7A02 = A02(c176128Kb);
            String str = userKey.f3830id;
            C24750yX.A0C(str);
            boolean zContains = ((C8HQ) interfaceC22287Aj7A02).A0G.contains(str);
            c176128Kb.A0I.A00.get();
            int i = 5;
            if (Optional.fromNullable(((C8r3) c176128Kb).A00).isPresent() && ((InterfaceC22321Aji) Optional.fromNullable(((C8r3) c176128Kb).A00).get()).getContext().getResources().getConfiguration().orientation == 2) {
                C0M4 c0m4 = c176128Kb.A0M.A00;
                C189568wO c189568wO = (C189568wO) c0m4.get();
                C189568wO.A00();
                if (AbstractC165607oQ.A0y(c189568wO.A00).size() > 0) {
                    C189568wO c189568wO2 = (C189568wO) c0m4.get();
                    C189568wO.A00();
                    GridItemSize gridItemSize = (GridItemSize) AbstractC165607oQ.A0y(c189568wO2.A00).get(userKey.f3830id);
                    if (gridItemSize == null || gridItemSize.height <= gridItemSize.width) {
                        if (!(((C8HR) C273418w.A0D(c176128Kb.A0P)).A00 instanceof C8HS)) {
                            i = 4;
                        }
                    }
                }
            }
            C98D c98dA03 = A03(c176128Kb);
            c98dA03.A01 = i;
            c98dA03.A0G = zContains;
            c176128Kb.A0a(new C186858qj(c98dA03));
        }
    }

    public static final void A0A(C176128Kb c176128Kb) {
        EmojiReactionsParticipantModel emojiReactionsParticipantModelA00;
        EmojiModel emojiModel;
        C98D c98dA03 = A03(c176128Kb);
        C190388xs c190388xs = (C190388xs) c176128Kb.A0k.getValue();
        EmojiReactionsModel emojiReactionsModel = c190388xs.A01;
        String str = null;
        if (emojiReactionsModel != null && (emojiReactionsParticipantModelA00 = C190388xs.A00(emojiReactionsModel, c190388xs.A02)) != null && (emojiReactionsParticipantModelA00.emojiExpiryTime * 1000) - C273418w.A00(c190388xs.A03) > 0 && (emojiModel = emojiReactionsParticipantModelA00.emoji) != null) {
            str = emojiModel.emojiId;
        }
        boolean z = ((C1928097t) c176128Kb.A0l.getValue()).A02;
        C98E c98e = c176128Kb.A0f;
        C189558wN c189558wN = c98e.A05;
        boolean z2 = false;
        if (c189558wN != null && c189558wN.A04) {
            z2 = true;
        }
        int i = ((C8HQ) A02(c176128Kb)).A02;
        C80113nm c80113nm = ((AbstractC191338zW) c176128Kb).A00;
        boolean z3 = C8CO.A00(c80113nm).A02;
        Integer num = C0RG.A0C;
        if (Optional.fromNullable(((C8r3) c176128Kb).A01).isPresent()) {
            Optional optionalFromNullable = Optional.fromNullable(((C8r3) c176128Kb).A01);
            boolean z4 = C8CO.A00(c80113nm).A02;
            if (!((C186858qj) optionalFromNullable.get()).A0D && ((C186858qj) optionalFromNullable.get()).A03 == 1 && !z4 && ((C8HQ) A02(c176128Kb)).A07 <= 2) {
                num = C0RG.A01;
            }
        }
        C189558wN c189558wN2 = new C189558wN(num, str, i, z, z2, z3, c98e.A08);
        c98e.A05 = c189558wN2;
        c98dA03.A06 = c189558wN2;
        c176128Kb.A0a(new C186858qj(c98dA03));
    }

    public static final void A0B(C176128Kb c176128Kb) {
        String str;
        C98D c98dA03;
        C98E c98e = c176128Kb.A0f;
        UserKey userKey = c98e.A06;
        if (userKey != null) {
            boolean z = false;
            if (c98e.A04 != 1) {
                c98dA03 = A03(c176128Kb);
                c98dA03.A0L = false;
            } else {
                boolean z2 = A04(c176128Kb).B7d().A02;
                C4FH c4fh = (C4FH) c176128Kb.A0B.A00.get();
                String str2 = userKey.f3830id;
                C24750yX.A0C(str2);
                C8MC c8mcB4a = c4fh.B4a(str2);
                if (!z2 || c8mcB4a == null || (str = c8mcB4a.A07) == null || str.length() <= 0) {
                    str = null;
                }
                c98dA03 = A03(c176128Kb);
                if (z2 && str != null) {
                    z = true;
                }
                c98dA03.A0L = z;
                c98dA03.A09 = str;
            }
            c176128Kb.A0a(new C186858qj(c98dA03));
        }
    }

    public static final void A0C(C176128Kb c176128Kb) {
        if (!Optional.fromNullable(((C8r3) c176128Kb).A00).isPresent() || c176128Kb.A03 == null) {
            return;
        }
        C98D c98dA03 = A03(c176128Kb);
        InterfaceC22199AhX interfaceC22199AhX = c176128Kb.A03;
        if (interfaceC22199AhX == null) {
            throw AnonymousClass001.A0O();
        }
        c98dA03.A08 = interfaceC22199AhX.AX2(((InterfaceC22321Aji) Optional.fromNullable(((C8r3) c176128Kb).A00).get()).getContext());
        c176128Kb.A0a(new C186858qj(c98dA03));
    }

    @NeverInline
    public static final void A0D(C176128Kb c176128Kb) {
        Boolean boolA05 = A05(c176128Kb);
        if (boolA05 != null) {
            boolean zBooleanValue = boolA05.booleanValue();
            C98D c98dA03 = A03(c176128Kb);
            c98dA03.A0B = zBooleanValue;
            c176128Kb.A0a(new C186858qj(c98dA03));
        }
    }

    public static final void A0E(C176128Kb c176128Kb) {
        C98D c98dA03;
        C98E c98e = c176128Kb.A0f;
        if (c98e.A07 || c98e.A06 == null) {
            return;
        }
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c176128Kb.A0R.A00.get()).A01();
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        CallModel callModel = (CallModel) abstractC186988qxA01.A05(interfaceC881448s);
        if (callModel != null && callModel.inCallState == 7 && c98e.A04 == 1) {
            C4FH c4fh = (C4FH) C273418w.A0D(c176128Kb.A0B);
            UserKey userKey = c98e.A06;
            if (userKey == null) {
                throw AnonymousClass001.A0O();
            }
            String str = userKey.f3830id;
            C24750yX.A0C(str);
            C8MC c8mcB4a = c4fh.B4a(str);
            if (c8mcB4a == null) {
                return;
            }
            Boolean bool = (Boolean) A04(c176128Kb).B7d().A04().get();
            c98dA03 = A03(c176128Kb);
            C24750yX.A0F(bool);
            c98dA03.A0A = bool.booleanValue();
            c98dA03.A0C = c8mcB4a.A03.A06;
        } else {
            c98dA03 = A03(c176128Kb);
            c98dA03.A0A = false;
        }
        c176128Kb.A0a(new C186858qj(c98dA03));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0F(C176128Kb c176128Kb) {
        boolean z;
        C98E c98e = c176128Kb.A0f;
        if (c98e.A07 && c98e.A04 == 1) {
            C98D c98dA03 = A03(c176128Kb);
            if (((C40531pn) A04(c176128Kb)).A0P) {
                z = AnonymousClass001.A1U(A04(c176128Kb).B7d().A04().get());
            }
            c98dA03.A0A = z;
            c98dA03.A0C = !((C40531pn) A04(c176128Kb)).A0R;
            C186858qj.A00(c98dA03, c176128Kb);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0G(C176128Kb c176128Kb) {
        boolean z;
        C98D c98dA03 = A03(c176128Kb);
        C98E c98e = c176128Kb.A0f;
        if (c98e.A04 != 4) {
            z = c98e.A04 != 5;
        }
        c98dA03.A0M = z;
        c176128Kb.A0a(new C186858qj(c98dA03));
    }

    public static final void A0H(C176128Kb c176128Kb) {
        String str;
        C98E c98e = c176128Kb.A0f;
        if (c98e.A07) {
            return;
        }
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c176128Kb.A0R.A00.get()).A01();
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        CallModel callModel = (CallModel) abstractC186988qxA01.A05(interfaceC881448s);
        boolean z = false;
        String str2 = null;
        if (!((Ff3) c176128Kb.A0C.A00.get()).A00() && AbstractC165617oR.A0N(c176128Kb.A08).A07 != C0RG.A01 && C24750yX.areEqual(c176128Kb.A0d(), C93R.A00) && (((((C8HQ) A02(c176128Kb)).A02 == 0 || ((C8HQ) A02(c176128Kb)).A02 == 1) && callModel != null && C8R2.A0K(callModel) && callModel.inCallState != 2 && C8R2.A00(callModel) > 1) || (((C8HQ) A02(c176128Kb)).A02 == 1 && (((C40531pn) A04(c176128Kb)).A0Q || C8R2.A0L(callModel))))) {
            z = true;
        }
        UserKey userKey = c98e.A06;
        if (userKey != null) {
            C4FH c4fh = (C4FH) c176128Kb.A0B.A00.get();
            String str3 = userKey.f3830id;
            C24750yX.A0C(str3);
            C8MC c8mcB4a = c4fh.B4a(str3);
            if (c8mcB4a != null && (str = c8mcB4a.A07) != null && str.length() > 0) {
                str2 = str;
            }
        }
        C98D c98dA03 = A03(c176128Kb);
        c98dA03.A0K = z;
        c98dA03.A09 = str2;
        c176128Kb.A0a(new C186858qj(c98dA03));
    }

    public static final boolean A0I(MotionEvent motionEvent, C176128Kb c176128Kb) {
        UserKey userKey = c176128Kb.A0f.A06;
        InterfaceC22287Aj7 interfaceC22287Aj7A02 = A02(c176128Kb);
        C8J7 c8j7A0N = AbstractC165617oR.A0N(c176128Kb.A08);
        C18P.A1I(interfaceC22287Aj7A02, c8j7A0N);
        if (!C8r3.A0S(c176128Kb)) {
            return false;
        }
        Object objA0N = C8r3.A0N(c176128Kb);
        C24750yX.A0K(objA0N, "null cannot be cast to non-null type android.view.View");
        View view = (View) objA0N;
        C24750yX.A0G(view, 4);
        int bottom = view.getBottom();
        if (userKey != null) {
            String str = userKey.f3830id;
            C24750yX.A0C(str);
            if (((C8HQ) interfaceC22287Aj7A02).A0F.contains(str)) {
                bottom = (bottom - c8j7A0N.A06.bottom) - view.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190029);
            }
        }
        return motionEvent.getY() / (((float) bottom) - view.getY()) > 0.39999998f;
    }

    public final AbstractC198759aF A0d() {
        C189518wI c189518wI = (C189518wI) ((C80023nd) ((AbstractC191338zW) this).A00.AqB().invoke()).A00(C189518wI.class);
        if (c189518wI != null) {
            return c189518wI.A02;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0e() {
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) this.A0R.A00.get()).A01();
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        int size = C8R2.A08((CallModel) abstractC186988qxA01.A05(interfaceC881448s)).size();
        C98D c98dA03 = A03(this);
        boolean z = true;
        if ((size != 2 || this.A0f.A04 != 2) && (!A02(this).D9H() || ((C8HQ) A02(this)).A02 != 1)) {
            C98E c98e = this.A0f;
            if (c98e.A04 != 4) {
                this.A0I.A00.get();
                if (A02(this).D9H() && ((C8HQ) A02(this)).A02 == 0) {
                    C0M4 c0m4 = this.A0M.A00;
                    C189568wO c189568wO = (C189568wO) c0m4.get();
                    C189568wO.A00();
                    ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(c189568wO.A00);
                    C24750yX.A0C(immutableMapCopyOf);
                    if (immutableMapCopyOf.size() == 1 && c98e.A06 != null) {
                        C189568wO c189568wO2 = (C189568wO) c0m4.get();
                        C189568wO.A00();
                        ImmutableMap immutableMapCopyOf2 = ImmutableMap.copyOf(c189568wO2.A00);
                        C24750yX.A0C(immutableMapCopyOf2);
                        UserKey userKey = c98e.A06;
                        if (userKey == null) {
                            throw AnonymousClass001.A0O();
                        }
                        GridItemSize gridItemSize = (GridItemSize) immutableMapCopyOf2.get(userKey.f3830id);
                        if (gridItemSize != null) {
                            if (!((((C8HQ) A02(this)).A04 == 1) ^ AbstractC165627oS.A1W(gridItemSize.height, gridItemSize.width))) {
                            }
                        }
                    }
                } else {
                    z = false;
                }
            }
        }
        c98dA03.A0H = z;
        c98dA03.A04 = A01(this, size);
        A0a(new C186858qj(c98dA03));
    }
}
