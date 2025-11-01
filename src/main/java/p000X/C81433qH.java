package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.distribgw.client.presence.streamhandler.PresenceStreamHandler;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Set;

/* renamed from: X.3qH */
/* loaded from: classes3.dex */
public final class C81433qH {
    public static final Set A08 = AbstractC061004r.A0G(new EnumC81693qi[]{EnumC81693qi.A1f, EnumC81693qi.A0w, EnumC81693qi.A1n, EnumC81693qi.A0I});
    public NoteTypeEnum A00;
    public Long A01;
    public String A02;
    public EnumC81683qh A03;
    public Long A04;
    public final C273418w A05;
    public final C273418w A06;
    public final FbUserSession A07;

    public C81433qH(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A07 = fbUserSession;
        this.A06 = C273518x.A00(83206);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 83208);
    }

    public static final int A00(NotesAudienceControlType notesAudienceControlType) {
        int iOrdinal = notesAudienceControlType.ordinal();
        int i = 1;
        if (iOrdinal != 0) {
            i = 2;
            if (iOrdinal != 1) {
                i = 3;
                if (iOrdinal != 2) {
                    i = 4;
                    if (iOrdinal != 3) {
                        i = 5;
                        if (iOrdinal != 4) {
                            throw new C0zg();
                        }
                    }
                }
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(EnumC81693qi enumC81693qi, EnumC131656Hr enumC131656Hr, C2KN c2kn, C2KO c2ko, EnumC56827SXp enumC56827SXp, EnumC81763qp enumC81763qp, C2KS c2ks, C2KS c2ks2, C2KL c2kl, C81433qH c81433qH, Boolean bool, Integer num, Long l, Long l2, long j, long j2, long j3, boolean z) {
        C91374Ok c91374Ok;
        C91364Oj c91364Oj;
        C91334Og c91334Og;
        C91354Oi c91354Oi;
        C4Om c4Om;
        String str;
        C91314Oe c91314Oe;
        C91304Oc c91304Oc;
        C2KS c2ks3 = c2ks2;
        Long l3 = l2;
        C24750yX.A0G(enumC81763qp, 11);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1689));
        C91394On c91394On = new C91394On();
        c91394On.A06("id", Long.valueOf(j));
        if (AbstractC12100Xa.A15(A08, enumC81693qi)) {
            c91374Ok = null;
        } else {
            c91374Ok = new C91374Ok();
            c91374Ok.A06("id", l);
        }
        if (j2 != 0) {
            c91364Oj = new C91364Oj();
            c91364Oj.A06("music_id", Long.valueOf(j2));
        } else {
            c91364Oj = null;
        }
        C91384Ol c91384Ol = new C91384Ol();
        c91384Ol.A01(enumC81763qp, "status");
        if (enumC81693qi != null) {
            c91334Og = new C91334Og();
            c91334Og.A01(enumC81693qi, "type");
        } else {
            c91334Og = null;
        }
        if (j3 != 0) {
            c91354Oi = new C91354Oi();
            c91354Oi.A07("consistent_thread_fbid", String.valueOf(j3));
        } else {
            c91354Oi = null;
        }
        EnumC131656Hr enumC131656Hr2 = EnumC131656Hr.A0D;
        if (enumC131656Hr != enumC131656Hr2) {
            if (l2 == null) {
                c4Om = null;
            }
            C91344Oh c91344Oh = new C91344Oh();
            c91344Oh.A01(c2ks, "type");
            c91344Oh.A02(c91394On, "user");
            c91344Oh.A02(c91374Ok, "note");
            c91344Oh.A02(c91364Oj, "music");
            c91344Oh.A02(c91384Ol, PresenceStreamHandler.STREAM_NAME);
            c91344Oh.A02(c91334Og, "button");
            c91344Oh.A02(c4Om, "ranking");
            c91344Oh.A02(c91354Oi, C18M.A00(1585));
            str = c81433qH.A02;
            if (str == null) {
                c91314Oe = new C91314Oe();
                c91314Oe.A07("id", str);
            } else {
                c91314Oe = null;
            }
            C4Ob c4Ob = new C4Ob();
            if (c2ks2 == null) {
                int iOrdinal = enumC131656Hr.ordinal();
                c2ks3 = iOrdinal != 23 ? iOrdinal != 67 ? iOrdinal != 55 ? null : C2KS.A0k : C2KS.A0i : z ? C2KS.A15 : C2KS.A14;
            }
            c4Ob.A01(c2ks3, "type");
            C4Oa c4Oa = null;
            c4Ob.A02(null, "button");
            if (enumC56827SXp == null) {
                c91304Oc = new C91304Oc();
                c91304Oc.A01(enumC56827SXp, "type");
            } else {
                c91304Oc = null;
            }
            c4Ob.A02(c91304Oc, "notification");
            C4Od c4Od = new C4Od();
            c4Od.A03("is_close_connection", null);
            c4Od.A02(c91314Oe, "session");
            c4Od.A02(c4Ob, "entrypoint");
            if (enumC131656Hr == enumC131656Hr2) {
                c4Oa = new C4Oa();
                c4Oa.A01(z ? C2KS.A15 : C2KS.A14, C18M.A00(76));
                c4Oa.A03("is_direct_suggested_reply", bool);
            }
            c4Od.A02(c4Oa, "click");
            if (c62112rgA0A.isSampled()) {
                return;
            }
            c62112rgA0A.A5q(c2kl, "event_type");
            C91324Of c91324Of = new C91324Of();
            AbstractC76803hP.A0R(c2kn, c2ko, enumC131656Hr, c91324Of);
            C62112rg.A01(c91324Of, c91344Oh, c62112rgA0A);
            c62112rgA0A.A7h(c4Od, "action_context");
            c62112rgA0A.Beo();
            return;
        }
        l3 = 0L;
        c4Om = new C4Om();
        c4Om.A06("absolute_position", l3);
        c4Om.A06("relative_position", num != null ? Long.valueOf(num.intValue()) : null);
        C91344Oh c91344Oh2 = new C91344Oh();
        c91344Oh2.A01(c2ks, "type");
        c91344Oh2.A02(c91394On, "user");
        c91344Oh2.A02(c91374Ok, "note");
        c91344Oh2.A02(c91364Oj, "music");
        c91344Oh2.A02(c91384Ol, PresenceStreamHandler.STREAM_NAME);
        c91344Oh2.A02(c91334Og, "button");
        c91344Oh2.A02(c4Om, "ranking");
        c91344Oh2.A02(c91354Oi, C18M.A00(1585));
        str = c81433qH.A02;
        if (str == null) {
        }
        C4Ob c4Ob2 = new C4Ob();
        if (c2ks2 == null) {
        }
        c4Ob2.A01(c2ks3, "type");
        C4Oa c4Oa2 = null;
        c4Ob2.A02(null, "button");
        if (enumC56827SXp == null) {
        }
        c4Ob2.A02(c91304Oc, "notification");
        C4Od c4Od2 = new C4Od();
        c4Od2.A03("is_close_connection", null);
        c4Od2.A02(c91314Oe, "session");
        c4Od2.A02(c4Ob2, "entrypoint");
        if (enumC131656Hr == enumC131656Hr2) {
        }
        c4Od2.A02(c4Oa2, "click");
        if (c62112rgA0A.isSampled()) {
        }
    }

    public static final void A02(EnumC81693qi enumC81693qi, EnumC131656Hr enumC131656Hr, C2KN c2kn, C2KO c2ko, EnumC56827SXp enumC56827SXp, EnumC81763qp enumC81763qp, C2KS c2ks, C81433qH c81433qH, Integer num, Long l, long j, long j2, boolean z) {
        A01(enumC81693qi, enumC131656Hr, c2kn, c2ko, enumC56827SXp, enumC81763qp, c2ks, null, C2KL.SINGLE_CLICK, c81433qH, null, num, l, null, j, j2, 0L, z);
    }

    public static final void A03(EnumC81683qh enumC81683qh, NoteTypeEnum noteTypeEnum, C81433qH c81433qH, Long l, int i, boolean z, boolean z2) {
        Long l2;
        int iA00;
        boolean z3;
        int i2;
        int i3;
        C24750yX.A0G(enumC81683qh, 0);
        if (z2) {
            c81433qH.A02 = C18O.A0e();
            c81433qH.A03 = enumC81683qh;
        } else {
            c81433qH.A02 = null;
        }
        c81433qH.A01 = l;
        c81433qH.A00 = noteTypeEnum;
        if (z) {
            iA00 = A00(((C126815yE) C273418w.A0D(c81433qH.A05)).A01());
            l2 = null;
            i2 = Integer.MIN_VALUE;
            z3 = false;
            i3 = Integer.MIN_VALUE;
        } else {
            l2 = null;
            iA00 = Integer.MIN_VALUE;
            z3 = false;
            i2 = Integer.MIN_VALUE;
            i3 = Integer.MIN_VALUE;
        }
        A04(enumC81683qh, c81433qH, z3, l2, 0, i, iA00, i2, i3);
    }

    public static final void A04(EnumC81683qh enumC81683qh, C81433qH c81433qH, Boolean bool, Long l, int i, int i2, int i3, int i4, int i5) {
        FbUserSession fbUserSession = c81433qH.A07;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1870));
        NoteTypeEnum noteTypeEnum = c81433qH.A00;
        ArrayList arrayListA00 = noteTypeEnum != null ? AbstractC82943sz.A00(fbUserSession, noteTypeEnum, Capabilities.A02, null, false) : null;
        Long l2 = bool.equals(AnonymousClass001.A0K()) ? null : c81433qH.A01;
        String str = c81433qH.A02;
        if (c62112rgA0A.isSampled()) {
            C62112rg.A07(c62112rgA0A, "event", i);
            C62112rg.A07(c62112rgA0A, TraceFieldType.SessionType, i2);
            if (enumC81683qh == null && (enumC81683qh = c81433qH.A03) == null) {
                enumC81683qh = EnumC81683qh.AN_TRAY;
            }
            c62112rgA0A.A5q(enumC81683qh, "entry_point");
            c62112rgA0A.A7f("msgr_note_session_id", str);
            c62112rgA0A.A6X("note_id", l2);
            c62112rgA0A.A5N(AbstractC56223RyW.A00(94), Boolean.valueOf(((C31951Xi) C273418w.A0D(c81433qH.A06)).A07()));
            c62112rgA0A.A7u("note_content_types", arrayListA00);
            if (i3 != Integer.MIN_VALUE) {
                C62112rg.A07(c62112rgA0A, "audience", i3);
            } else {
                c62112rgA0A.A7f("audience", null);
            }
            if (i4 != Integer.MIN_VALUE) {
                C62112rg.A07(c62112rgA0A, "audience_controls_click_target", i4);
            } else {
                c62112rgA0A.A7f("audience_controls_click_target", null);
            }
            String strA00 = AbstractC93724aA.A00(140);
            if (i5 != Integer.MIN_VALUE) {
                C62112rg.A07(c62112rgA0A, strA00, i5);
            } else {
                c62112rgA0A.A7f(strA00, null);
            }
            c62112rgA0A.A6X("song_video_id", l);
            c62112rgA0A.Beo();
        }
    }

    public static final void A05(C81433qH c81433qH, int i) {
        A04(null, c81433qH, Boolean.FALSE, null, i, 0, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public static final void A06(C81433qH c81433qH, int i, int i2) {
        A04(null, c81433qH, Boolean.FALSE, null, i, i2, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public final EnumC81763qp A07(EnumC53342Zk enumC53342Zk, boolean z) {
        if (z) {
            return EnumC81763qp.SELF;
        }
        if (!((C31951Xi) C273418w.A0D(this.A06)).A07()) {
            return EnumC81763qp.DISABLED;
        }
        int iOrdinal = enumC53342Zk.ordinal();
        return iOrdinal != 0 ? iOrdinal != 2 ? EnumC81763qp.OFFLINE : EnumC81763qp.RECENTLY_ACTIVE : EnumC81763qp.ACTIVE_NOW;
    }

    public final void A08() {
        this.A02 = null;
        this.A03 = null;
        this.A01 = null;
        this.A00 = null;
    }

    public final void A09(int i, long j) {
        if (this.A04 == null) {
            Long lValueOf = Long.valueOf(j);
            this.A04 = lValueOf;
            A04(null, this, C18N.A0g(), lValueOf, 24, i, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    public final void A0A(long j, int i) {
        Long l = this.A04;
        if (l == null || l.longValue() != j) {
            return;
        }
        A04(null, this, C18N.A0g(), Long.valueOf(j), 25, i, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.A04 = null;
    }

    public final void A0B(long j, long j2) {
        C2KL c2kl = C2KL.SINGLE_CLICK;
        C2KN c2kn = C2KN.A0N;
        C2KO c2ko = C2KO.A05;
        A01(EnumC81693qi.A0B, EnumC131656Hr.A0h, c2kn, c2ko, null, EnumC81763qp.OFFLINE, C2KS.A06, null, c2kl, this, null, null, Long.valueOf(j), 2L, j2, 0L, 0L, false);
    }

    public final void A0C(long j, long j2, boolean z, int i) {
        C2KL c2kl = C2KL.SINGLE_CLICK;
        C2KN c2kn = C2KN.A0N;
        C2KO c2ko = C2KO.A04;
        A01(null, EnumC131656Hr.A0h, c2kn, c2ko, null, EnumC81763qp.OFFLINE, z ? C2KS.A12 : C2KS.A0j, null, c2kl, this, null, Integer.valueOf(i), Long.valueOf(j), 1L, j2, 0L, 0L, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0D(EnumC81693qi enumC81693qi, EnumC131656Hr enumC131656Hr, C2KN c2kn, C2KO c2ko, EnumC56827SXp enumC56827SXp, EnumC81763qp enumC81763qp, C2KS c2ks, C2KL c2kl, int i, long j, long j2, long j3, boolean z) {
        C91464Ov c91464Ov;
        C91444Ot c91444Ot;
        long j4;
        String str;
        C91424Or c91424Or;
        C4Op c4Op;
        C24750yX.A0G(enumC81763qp, 10);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1690));
        C91504Oz c91504Oz = new C91504Oz();
        c91504Oz.A06("id", Long.valueOf(j2));
        C91474Ow c91474Ow = new C91474Ow();
        c91474Ow.A06("id", Long.valueOf(j));
        if (j3 != 0) {
            c91464Ov = new C91464Ov();
            c91464Ov.A06("music_id", Long.valueOf(j3));
        } else {
            c91464Ov = null;
        }
        C91484Ox c91484Ox = new C91484Ox();
        c91484Ox.A01(enumC81763qp, "status");
        if (enumC81693qi != null) {
            c91444Ot = new C91444Ot();
            c91444Ot.A01(enumC81693qi, "type");
        } else {
            c91444Ot = null;
        }
        C91494Oy c91494Oy = new C91494Oy();
        c91494Oy.A06("relative_position", Long.valueOf(i));
        int iOrdinal = enumC131656Hr.ordinal();
        if (iOrdinal == 23) {
            j4 = 0;
        } else {
            if (iOrdinal != 67) {
                c91494Oy = null;
                C91454Ou c91454Ou = new C91454Ou();
                c91454Ou.A01(c2ks, "type");
                c91454Ou.A02(c91504Oz, "user");
                c91454Ou.A02(c91474Ow, "note");
                c91454Ou.A02(c91464Ov, "music");
                c91454Ou.A02(c91484Ox, PresenceStreamHandler.STREAM_NAME);
                c91454Ou.A02(c91444Ot, "button");
                c91454Ou.A02(c91494Oy, "ranking");
                str = this.A02;
                if (str == null) {
                    c91424Or = new C91424Or();
                    c91424Or.A07("id", str);
                } else {
                    c91424Or = null;
                }
                C91404Oo c91404Oo = new C91404Oo();
                c91404Oo.A01(iOrdinal == 23 ? iOrdinal != 67 ? iOrdinal != 55 ? null : C2KS.A0k : C2KS.A0i : z ? C2KS.A15 : C2KS.A14, "type");
                c91404Oo.A02(null, "button");
                if (enumC56827SXp == null) {
                    c4Op = new C4Op();
                    c4Op.A01(enumC56827SXp, "type");
                } else {
                    c4Op = null;
                }
                c91404Oo.A02(c4Op, "notification");
                C91414Oq c91414Oq = new C91414Oq();
                c91414Oq.A03("is_close_connection", null);
                c91414Oq.A02(c91424Or, "session");
                c91414Oq.A02(c91404Oo, "entrypoint");
                if (c62112rgA0A.isSampled()) {
                    return;
                }
                c62112rgA0A.A5q(c2kl, "event_type");
                C91434Os c91434Os = new C91434Os();
                AbstractC76803hP.A0R(c2kn, c2ko, enumC131656Hr, c91434Os);
                C62112rg.A01(c91434Os, c91454Ou, c62112rgA0A);
                c62112rgA0A.A7h(c91414Oq, "action_context");
                c62112rgA0A.Beo();
                return;
            }
            j4 = 1;
        }
        c91494Oy.A06("absolute_position", Long.valueOf(j4));
        C91454Ou c91454Ou2 = new C91454Ou();
        c91454Ou2.A01(c2ks, "type");
        c91454Ou2.A02(c91504Oz, "user");
        c91454Ou2.A02(c91474Ow, "note");
        c91454Ou2.A02(c91464Ov, "music");
        c91454Ou2.A02(c91484Ox, PresenceStreamHandler.STREAM_NAME);
        c91454Ou2.A02(c91444Ot, "button");
        c91454Ou2.A02(c91494Oy, "ranking");
        str = this.A02;
        if (str == null) {
        }
        C91404Oo c91404Oo2 = new C91404Oo();
        c91404Oo2.A01(iOrdinal == 23 ? iOrdinal != 67 ? iOrdinal != 55 ? null : C2KS.A0k : C2KS.A0i : z ? C2KS.A15 : C2KS.A14, "type");
        c91404Oo2.A02(null, "button");
        if (enumC56827SXp == null) {
        }
        c91404Oo2.A02(c4Op, "notification");
        C91414Oq c91414Oq2 = new C91414Oq();
        c91414Oq2.A03("is_close_connection", null);
        c91414Oq2.A02(c91424Or, "session");
        c91414Oq2.A02(c91404Oo2, "entrypoint");
        if (c62112rgA0A.isSampled()) {
        }
    }

    public final void A0E(EnumC81693qi enumC81693qi, EnumC131656Hr enumC131656Hr, C2KO c2ko, EnumC56827SXp enumC56827SXp, C2KS c2ks, EnumC53342Zk enumC53342Zk, int i, long j, long j2, long j3, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(enumC131656Hr, 0);
        C24750yX.A0G(enumC53342Zk, 9);
        A02(enumC81693qi, enumC131656Hr, z ? C2KN.A05 : C2KN.A0N, c2ko, enumC56827SXp, A07(enumC53342Zk, z3), c2ks, this, Integer.valueOf(i), Long.valueOf(j), j2, j3, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0F(EnumC81693qi enumC81693qi, EnumC53342Zk enumC53342Zk, long j, long j2) {
        C2KS c2ks;
        C2KN c2kn = C2KN.A0N;
        C2KO c2ko = C2KO.A05;
        EnumC131656Hr enumC131656Hr = EnumC131656Hr.A0h;
        if (enumC81693qi == null) {
            c2ks = C2KS.A12;
        } else {
            int iOrdinal = enumC81693qi.ordinal();
            if (iOrdinal == 118) {
                c2ks = C2KS.A0j;
            } else if (iOrdinal == 77 || iOrdinal == 135 || iOrdinal == 144) {
                c2ks = C2KS.A0S;
            }
        }
        A02(enumC81693qi, enumC131656Hr, c2kn, c2ko, null, A07(enumC53342Zk, false), c2ks, this, null, Long.valueOf(j), j2, 0L, false);
    }

    public final void A0G(C2KO c2ko, C2KS c2ks, long j, long j2) {
        C2KL c2kl = C2KL.SINGLE_CLICK;
        C2KN c2kn = C2KN.A0N;
        A01(EnumC81693qi.A0c, EnumC131656Hr.A0h, c2kn, c2ko, null, EnumC81763qp.OFFLINE, C2KS.A06, c2ks, c2kl, this, null, null, Long.valueOf(j), null, j2, 0L, 0L, false);
    }

    public final void A0H(C2KS c2ks, long j, long j2) {
        C2KL c2kl = C2KL.SINGLE_CLICK;
        C2KN c2kn = C2KN.A0N;
        C2KO c2ko = C2KO.A08;
        A01(EnumC81693qi.A1V, EnumC131656Hr.A0h, c2kn, c2ko, null, EnumC81763qp.OFFLINE, C2KS.A06, c2ks, c2kl, this, null, null, Long.valueOf(j), null, j2, 0L, 0L, false);
    }

    @NeverInline
    public final void A0I(EnumC81683qh enumC81683qh, int i) {
        A04(enumC81683qh, this, AnonymousClass001.A0K(), null, 12, 2, Integer.MIN_VALUE, Integer.MIN_VALUE, i);
    }

    public final void A0J(NoteTypeEnum noteTypeEnum, Long l) {
        if (l != null) {
            this.A01 = l;
        }
        if (noteTypeEnum != null) {
            this.A00 = noteTypeEnum;
        }
        A04(null, this, AnonymousClass001.A0K(), null, 11, 2, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}
