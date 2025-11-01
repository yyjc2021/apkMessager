package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.location.platform.api.Location;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3qI */
/* loaded from: classes3.dex */
public final class C81443qI {
    public final C273418w A00;
    public final C273418w A01;
    public final String A02;
    public final C273418w A03;

    public C81443qI(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = C273518x.A00(16518);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 83211);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 83208);
        this.A02 = A00(this).A02;
    }

    @NeverInline
    public static final C81433qH A00(C81443qI c81443qI) {
        return (C81433qH) c81443qI.A03.A00.get();
    }

    public static final void A01(EnumC26005CNf enumC26005CNf, EnumC81693qi enumC81693qi, EnumC81693qi enumC81693qi2, EnumC26006CNg enumC26006CNg, EnumC131656Hr enumC131656Hr, C2KN c2kn, C2KO c2ko, C2KS c2ks, C81443qI c81443qI, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, String str) {
        C4P7 c4p7;
        C4PF c4pf;
        C4PB c4pb;
        C4P9 c4p9;
        C4PE c4pe;
        C4PD c4pd;
        C4PC c4pc;
        C4PA c4pa;
        C4P3 c4p3;
        C4P1 c4p1;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c81443qI.A00), C18M.A00(1731));
        if (c62112rgA0A.isSampled()) {
            if (enumC81693qi != null) {
                c4p7 = new C4P7();
                c4p7.A01(enumC81693qi, "type");
            } else {
                c4p7 = null;
            }
            if (l != null) {
                c4pf = new C4PF();
                c4pf.A06("id", l);
            } else {
                c4pf = null;
            }
            if (l2 != null) {
                c4pb = new C4PB();
                c4pb.A06("id", l2);
            } else {
                c4pb = null;
            }
            if (l4 == null || l4.longValue() == 0) {
                c4p9 = null;
            } else {
                c4p9 = new C4P9();
                c4p9.A06("id", l4);
            }
            if (l6 != null) {
                c4pe = new C4PE();
                c4pe.A06("story_id", l6);
            } else {
                c4pe = null;
            }
            if (l5 != null) {
                c4pd = new C4PD();
                c4pd.A06("id", l5);
            } else {
                c4pd = null;
            }
            if (l7 != null) {
                c4pc = new C4PC();
                c4pc.A06("relative_position", l7);
            } else {
                c4pc = null;
            }
            if (str != null) {
                c4pa = new C4PA();
                c4pa.A07("easter_egg_id", str);
            } else {
                c4pa = null;
            }
            C4P8 c4p8 = new C4P8();
            c4p8.A01(c2ks, "type");
            c4p8.A02(c4pf, "user");
            c4p8.A02(c4pb, "note");
            c4p8.A02(c4p9, "music");
            c4p8.A02(c4pe, "story");
            c4p8.A02(c4pd, "story_bucket");
            c4p8.A02(c4p7, "button");
            c4p8.A02(c4pc, "ranking");
            c4p8.A02(c4pa, "note_customization");
            if (l3 == null && enumC26005CNf == null && enumC26006CNg == null) {
                c4p3 = null;
            } else {
                c4p3 = new C4P3();
                C4P4 c4p4 = new C4P4();
                c4p4.A06("id", l3);
                c4p3.A02(c4p4, "previous_note");
                c4p3.A01(enumC26005CNf, "audience_control_option");
                c4p3.A01(enumC26006CNg, "duration_option");
            }
            if (enumC81693qi2 != null) {
                c4p1 = new C4P1();
                c4p1.A01(C2KS.A06, "type");
                C4P0 c4p0 = new C4P0();
                c4p0.A01(enumC81693qi2, "type");
                c4p1.A02(c4p0, "button");
            } else {
                c4p1 = null;
            }
            C4P2 c4p2 = new C4P2();
            C4P5 c4p5 = new C4P5();
            String str2 = c81443qI.A02;
            if (str2 == null) {
                str2 = "";
            }
            c4p5.A07("id", str2);
            c4p2.A02(c4p5, "session");
            c4p2.A02(c4p1, "entrypoint");
            c4p2.A02(c4p3, "note");
            c62112rgA0A.A0C();
            C4P6 c4p6 = new C4P6();
            AbstractC76803hP.A0R(c2kn, c2ko, enumC131656Hr, c4p6);
            C62112rg.A01(c4p6, c4p8, c62112rgA0A);
            c62112rgA0A.A7h(c4p2, "action_context");
            c62112rgA0A.Beo();
        }
    }

    public static final void A02(EnumC26005CNf enumC26005CNf, EnumC81693qi enumC81693qi, EnumC81693qi enumC81693qi2, EnumC26006CNg enumC26006CNg, EnumC131656Hr enumC131656Hr, C2KN c2kn, C2KO c2ko, C2KS c2ks, C81443qI c81443qI, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, String str) {
        C81703qj c81703qj;
        C81713qk c81713qk;
        C4PK c4pk;
        C1285664a c1285664a;
        C1285764b c1285764b;
        C4PL c4pl;
        C4PI c4pi;
        C4PH c4ph;
        C4PM c4pm;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c81443qI.A00), C18M.A00(1732));
        if (c62112rgA0A.isSampled()) {
            if (enumC81693qi != null) {
                c81703qj = new C81703qj();
                c81703qj.A01(enumC81693qi, "type");
            } else {
                c81703qj = null;
            }
            if (l != null) {
                c81713qk = new C81713qk();
                c81713qk.A06("id", l);
            } else {
                c81713qk = null;
            }
            if (l3 != null) {
                c4pk = new C4PK();
                c4pk.A06("id", l3);
            } else {
                c4pk = null;
            }
            if (l5 != null) {
                c1285664a = new C1285664a();
                c1285664a.A06("story_id", l5);
            } else {
                c1285664a = null;
            }
            if (l4 != null) {
                c1285764b = new C1285764b();
                c1285764b.A06("id", l4);
            } else {
                c1285764b = null;
            }
            if (str != null) {
                c4pl = new C4PL();
                c4pl.A07("easter_egg_id", str);
            } else {
                c4pl = null;
            }
            if (l2 == null && enumC26005CNf == null && enumC26006CNg == null) {
                c4pi = null;
            } else {
                c4pi = new C4PI();
                C4PJ c4pj = new C4PJ();
                c4pj.A06("id", l2);
                c4pi.A02(c4pj, "previous_note");
                c4pi.A01(enumC26005CNf, "audience_control_option");
                c4pi.A01(enumC26006CNg, "duration_option");
            }
            if (enumC81693qi2 != null) {
                c4ph = new C4PH();
                c4ph.A01(C2KS.A06, "type");
                C4PG c4pg = new C4PG();
                c4pg.A01(enumC81693qi2, "type");
                c4ph.A02(c4pg, "button");
            } else {
                c4ph = null;
            }
            C81723ql c81723ql = new C81723ql();
            C81733qm c81733qm = new C81733qm();
            String str2 = c81443qI.A02;
            if (str2 == null) {
                str2 = "";
            }
            c81733qm.A07("id", str2);
            c81723ql.A02(c81733qm, "session");
            c81723ql.A02(c4ph, "entrypoint");
            c81723ql.A02(c4pi, "note");
            if (l6 != null) {
                c4pm = new C4PM();
                c4pm.A06("relative_position", l6);
            } else {
                c4pm = null;
            }
            C81743qn c81743qn = new C81743qn();
            c81743qn.A01(c2ks, "type");
            c81743qn.A02(c81713qk, "user");
            c81743qn.A02(null, "note");
            c81743qn.A02(c4pk, "music");
            c81743qn.A02(c1285664a, "story");
            c81743qn.A02(c81703qj, "button");
            c81743qn.A02(c1285764b, "story_bucket");
            c81743qn.A02(c4pm, "ranking");
            c81743qn.A02(c4pl, "note_customization");
            c62112rgA0A.A0B();
            C81753qo c81753qo = new C81753qo();
            AbstractC76803hP.A0R(c2kn, c2ko, enumC131656Hr, c81753qo);
            C62112rg.A01(c81753qo, c81743qn, c62112rgA0A);
            c62112rgA0A.A7h(c81723ql, "action_context");
            c62112rgA0A.Beo();
        }
    }

    public static final void A03(EnumC81693qi enumC81693qi, EnumC81693qi enumC81693qi2, EnumC131656Hr enumC131656Hr, C2KO c2ko, C2KS c2ks, C81443qI c81443qI, Long l, Long l2) {
        A01(null, enumC81693qi, enumC81693qi2, null, enumC131656Hr, C2KN.A0M, c2ko, c2ks, c81443qI, l, null, null, l2, null, null, null, null);
    }

    @NeverInline
    public static final void A04(EnumC81693qi enumC81693qi, EnumC81693qi enumC81693qi2, EnumC131656Hr enumC131656Hr, C2KO c2ko, C81443qI c81443qI, Long l, Long l2, Long l3, Long l4) {
        A01(null, enumC81693qi, enumC81693qi2, null, enumC131656Hr, C2KN.A0M, c2ko, C2KS.A06, c81443qI, l, null, l2, l3, null, null, l4, null);
    }

    public static final void A05(EnumC26022CNw enumC26022CNw, C81443qI c81443qI, String str, String str2, String str3, String str4, String str5) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c81443qI.A00), "music_picker_event");
        if (c62112rgA0A.isSampled()) {
            C4PQ c4pq = new C4PQ();
            c4pq.A07("audio_cluster_id", str4);
            c4pq.A07(AbstractC44809L6o.A00(543), "2282005535164995");
            c4pq.A07(AbstractC22351AkC.A00(28), str5);
            c62112rgA0A.A7f("session_id", str);
            c62112rgA0A.A5q(enumC26022CNw, "product");
            c62112rgA0A.A7f("action", str3);
            c62112rgA0A.A7f(AbstractC44809L6o.A00(41), str2);
            c62112rgA0A.A7h(c4pq, Location.EXTRAS);
            c62112rgA0A.A5q(Pip.NOTES, "product_surface");
            c62112rgA0A.Beo();
        }
    }

    public final void A06() {
        NotesAudienceControlType notesAudienceControlTypeA01 = ((C126815yE) C273418w.A0D(this.A01)).A01();
        A00(this);
        C81433qH.A04(null, A00(this), false, null, 1, 0, C81433qH.A00(notesAudienceControlTypeA01), Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public final void A07(int i) {
        C81433qH.A04(null, A00(this), false, null, 16, 0, Integer.MIN_VALUE, i, Integer.MIN_VALUE);
    }

    public final void A08(EnumC26005CNf enumC26005CNf, EnumC81693qi enumC81693qi, EnumC81693qi enumC81693qi2, EnumC26006CNg enumC26006CNg, EnumC131656Hr enumC131656Hr, Long l) {
        A01(enumC26005CNf, enumC81693qi, enumC81693qi2, enumC26006CNg, enumC131656Hr, C2KN.A0M, C2KO.A0m, C2KS.A06, this, null, null, l, null, null, null, null, null);
    }

    @NeverInline
    public final void A09(EnumC81693qi enumC81693qi, EnumC81693qi enumC81693qi2, EnumC131656Hr enumC131656Hr, C2KO c2ko, Long l) {
        A02(null, enumC81693qi, enumC81693qi2, null, enumC131656Hr, C2KN.A0M, c2ko, C2KS.A06, this, null, null, null, null, null, l, null);
    }
}
