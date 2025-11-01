package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.plugins.contactinfomenu.hidecontactmenuitem.HideContactMenuItemImplementation;
import com.facebook.messaging.graph.plugins.contactinfomenu.messagecontactmenuitem.MessageContactMenuItemImplementation;
import com.facebook.messaging.graph.plugins.contactinfomenu.mutestorymenuitem.MuteStoryMenuItemImplementation;
import com.facebook.messaging.graph.plugins.contactinfomenu.viewprofilecontactmenuitem.ViewProfileContactMenuItemImplementation;
import com.facebook.messaging.graph.plugins.sharecontact.entrypoints.contactmenuitem.ShareContactMenuItemImplementation;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.plugins.menu.reportmenuitem.ReportMenuItemImplementation;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GeC */
/* loaded from: classes7.dex */
public final class C34719GeC implements InterfaceC36328HOd {
    public int A00;
    public int A01;
    public Context A02;
    public C0X0 A03;
    public C2w4 A04;
    public FbUserSession A05;
    public C4H2 A06;
    public C33758FvC A07;
    public C48U A08;
    public MontageBucketPreview A09;
    public C1YE A0A;
    public GBI A0B;
    public Note A0C;
    public User A0D;
    public String A0E;
    public boolean A0F;
    public HideContactMenuItemImplementation A0G;
    public MessageContactMenuItemImplementation A0H;
    public MuteStoryMenuItemImplementation A0I;
    public ViewProfileContactMenuItemImplementation A0J;
    public ShareContactMenuItemImplementation A0K;
    public ReportMenuItemImplementation A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    private int A00() {
        int i = this.A01;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A05() ? 1 : 0);
            int i3 = A1N;
            if (A06()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A01()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A08()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A03()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A07()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A02()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A04()) {
                i9 = i8 + 1;
            }
            this.A01 = i9;
            i2 = i9;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0052 A[Catch: Exception -> 0x0057, all -> 0x005d, TRY_LEAVE, TryCatch #0 {Exception -> 0x0057, blocks: (B:35:0x0014, B:37:0x0018, B:39:0x001e, B:42:0x0029, B:44:0x0033, B:45:0x0052, B:40:0x0023), top: B:57:0x0014, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Boolean boolBZU;
        if (this.A0M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0A;
            c1ye.A02("messaging.graph.contactinfomenu.hidecontactmenuitem.HideContactMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.contactinfomenu.GraphContactinfomenuKillSwitch")) == null) ? GHJ.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        String str = this.A0E;
                        FbUserSession fbUserSession = this.A05;
                        if (AbstractC34246GEp.A01(fbUserSession, str)) {
                            Context context = this.A02;
                            User user = this.A0D;
                            this.A0G = AbstractC26412Cd3.A00(context, this.A03, this.A04, fbUserSession, this.A08, this.A09, this.A0B, this.A0C, user, str, this.A00);
                            this.A0M = C1Y5.A02;
                        } else {
                            this.A0M = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    this.A0M = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0M != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x005c A[Catch: Exception -> 0x0061, all -> 0x0067, TRY_LEAVE, TryCatch #1 {Exception -> 0x0061, blocks: (B:36:0x0012, B:38:0x0016, B:40:0x001c, B:43:0x0027, B:45:0x0033, B:47:0x0055, B:48:0x005c, B:41:0x0021), top: B:60:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Boolean boolBZU;
        if (this.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0A;
            c1ye.A02("messaging.graph.contactinfomenu.messagecontactmenuitem.MessageContactMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.contactinfomenu.GraphContactinfomenuKillSwitch")) == null) ? GHJ.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A05;
                        if (AbstractC34247GEq.A01(fbUserSession, this.A09, this.A0F)) {
                            Context context = this.A02;
                            User user = this.A0D;
                            C33758FvC c33758FvC = this.A07;
                            AbstractC165637oT.A1P(context, user, fbUserSession);
                            MessageContactMenuItemImplementation messageContactMenuItemImplementation = new MessageContactMenuItemImplementation();
                            messageContactMenuItemImplementation.A00 = context;
                            messageContactMenuItemImplementation.A04 = user;
                            messageContactMenuItemImplementation.A03 = c33758FvC;
                            messageContactMenuItemImplementation.A01 = fbUserSession;
                            messageContactMenuItemImplementation.A02 = C27791Ba.A00(context, 68269);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0H = messageContactMenuItemImplementation;
                            this.A0N = C1Y5.A02;
                        } else {
                            this.A0N = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    this.A0N = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0N != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x005a A[Catch: Exception -> 0x005f, all -> 0x0065, TRY_LEAVE, TryCatch #0 {Exception -> 0x005f, blocks: (B:42:0x0012, B:44:0x0016, B:46:0x001c, B:49:0x0027, B:52:0x0034, B:54:0x003c, B:56:0x0059, B:57:0x005a, B:47:0x0021), top: B:69:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        Boolean boolBZU;
        if (this.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0A;
            c1ye.A02("messaging.graph.contactinfomenu.mutestorymenuitem.MuteStoryMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.contactinfomenu.GraphContactinfomenuKillSwitch")) == null) ? GHJ.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A05;
                        if (this.A09 != null) {
                            if (((C36251hR) C272118f.A01(98436)).A00()) {
                                Context context = this.A02;
                                User user = this.A0D;
                                AbstractC93764aE.A0j(1, context, user, fbUserSession);
                                MuteStoryMenuItemImplementation muteStoryMenuItemImplementation = new MuteStoryMenuItemImplementation();
                                muteStoryMenuItemImplementation.A00 = context;
                                muteStoryMenuItemImplementation.A02 = user;
                                muteStoryMenuItemImplementation.A01 = fbUserSession;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0I = muteStoryMenuItemImplementation;
                                this.A0O = C1Y5.A02;
                            } else {
                                this.A0O = C1Y5.A03;
                            }
                        }
                    }
                } catch (Exception e) {
                    this.A0O = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0O != C1Y5.A03;
    }

    private boolean A04() {
        Boolean boolBZU;
        if (this.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0A;
            c1ye.A02("messaging.graph.contactinfomenu.rankinginspector.RankingInspectorMenuImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.contactinfomenu.GraphContactinfomenuKillSwitch")) == null) ? GHJ.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        AbstractC272018e.A05(66263);
                    }
                    this.A0P = C1Y5.A03;
                } catch (Exception e) {
                    this.A0P = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0P != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0042 A[Catch: Exception -> 0x0047, all -> 0x004d, TRY_LEAVE, TryCatch #0 {Exception -> 0x0047, blocks: (B:35:0x0012, B:37:0x0016, B:39:0x001c, B:42:0x0027, B:44:0x0031, B:45:0x0042, B:40:0x0021), top: B:57:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        Boolean boolBZU;
        if (this.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0A;
            c1ye.A02("messaging.graph.contactinfomenu.viewprofilecontactmenuitem.ViewProfileContactMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.contactinfomenu.GraphContactinfomenuKillSwitch")) == null) ? GHJ.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A05;
                        User user = this.A0D;
                        if (AbstractC34248GEr.A01(user)) {
                            this.A0J = AbstractC33092Fjo.A00(this.A02, this.A03, fbUserSession, this.A0B, user);
                            this.A0Q = C1Y5.A02;
                        } else {
                            this.A0Q = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    this.A0Q = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0Q != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0054 A[Catch: Exception -> 0x0059, all -> 0x005f, TRY_LEAVE, TryCatch #0 {Exception -> 0x0059, blocks: (B:40:0x0016, B:42:0x001a, B:44:0x0020, B:52:0x003a, B:54:0x0044, B:55:0x0054, B:45:0x0025, B:47:0x002b, B:49:0x002f, B:50:0x0034), top: B:67:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0A;
            String strA00 = AbstractC165597oP.A00(11);
            c1ye.A02("messaging.graph.sharecontact.entrypoints.contactmenuitem.ShareContactMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47572Mkc.A00 != i || (bool = AbstractC47572Mkc.A01) == null) ? AbstractC47572Mkc.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        User user = this.A0D;
                        FbUserSession fbUserSession = this.A05;
                        if (AbstractC34249GEs.A01(fbUserSession, user)) {
                            this.A0K = new ShareContactMenuItemImplementation(this.A02, fbUserSession, this.A0B, user);
                            this.A0R = C1Y5.A02;
                        } else {
                            this.A0R = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    this.A0R = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0R != C1Y5.A03;
    }

    private boolean A07() {
        int i;
        if (this.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0A;
            c1ye.A02("presence.note.menu.inspectormenuitem.NoteInspectorMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || c4h2.BZU("com.facebook.presence.note.plugins.menu.NoteMenuKillSwitch") == null) && (AbstractC33622Fsh.A00 != (i = C1Y5.A00) || AbstractC33622Fsh.A01 == null)) {
                        AbstractC33622Fsh.A00(c1ye, atomicIntegerA15, i);
                    }
                    this.A0S = C1Y5.A03;
                } catch (Exception e) {
                    this.A0S = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0S != C1Y5.A03;
    }

    private boolean A08() {
        boolean zA00;
        Boolean bool;
        Note note;
        Boolean boolBZU;
        if (this.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0A;
            c1ye.A02("presence.note.menu.reportmenuitem.ReportMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.presence.note.plugins.menu.NoteMenuKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33622Fsh.A00 != i || (bool = AbstractC33622Fsh.A01) == null) ? AbstractC33622Fsh.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (!zA00 || (note = this.A0C) == null) {
                        this.A0T = C1Y5.A03;
                    } else {
                        Context context = this.A02;
                        User user = this.A0D;
                        C0X0 c0x0 = this.A03;
                        FbUserSession fbUserSession = this.A05;
                        AbstractC93764aE.A0j(1, context, user, c0x0);
                        C24750yX.A0G(fbUserSession, 5);
                        ReportMenuItemImplementation reportMenuItemImplementation = new ReportMenuItemImplementation();
                        reportMenuItemImplementation.A00 = context;
                        reportMenuItemImplementation.A04 = user;
                        reportMenuItemImplementation.A01 = c0x0;
                        reportMenuItemImplementation.A03 = note;
                        reportMenuItemImplementation.A02 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0L = reportMenuItemImplementation;
                        this.A0T = C1Y5.A02;
                    }
                } catch (Exception e) {
                    this.A0T = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0T != C1Y5.A03;
    }

    @Override // p000X.InterfaceC36328HOd
    public ArrayList Ag9() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0A;
        c1ye.A05("messaging.graph.contactinfomenuitem.ContactInfoMenuItemInterfaceSpec", "getContactMenuItem");
        try {
            ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
            try {
                if (A05()) {
                    ECG.A1K(c1ye, "getContactMenuItem", atomicIntegerA15);
                    try {
                        arrayListA0u.add(AbstractC34248GEr.A00(this.A02, this.A0D));
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A06()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.graph.sharecontact.entrypoints.contactmenuitem.ShareContactMenuItemImplementation", "getContactMenuItem");
                    arrayListA0u.add(AbstractC34249GEs.A00(this.A02));
                    C18P.A18(c1ye);
                }
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.graph.contactinfomenu.hidecontactmenuitem.HideContactMenuItemImplementation", "getContactMenuItem");
                    arrayListA0u.add(AbstractC34246GEp.A00(this.A02));
                    C18P.A18(c1ye);
                }
                if (A08()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("presence.note.menu.reportmenuitem.ReportMenuItemImplementation", "getContactMenuItem");
                    ReportMenuItemImplementation reportMenuItemImplementation = this.A0L;
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    Context context = reportMenuItemImplementation.A00;
                    arrayListA0u.add(new C34219GDc(null, ECH.A0v(context, 2132031642), ECH.A0u(context, 2132031642), hashSetA0x, 10, true));
                    C18P.A18(c1ye);
                }
                if (A03()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.graph.contactinfomenu.mutestorymenuitem.MuteStoryMenuItemImplementation", "getContactMenuItem");
                    MuteStoryMenuItemImplementation muteStoryMenuItemImplementation = this.A0I;
                    HashSet hashSetA0x2 = AnonymousClass001.A0x();
                    Context context2 = muteStoryMenuItemImplementation.A00;
                    arrayListA0u.add(new C34219GDc(null, ECH.A0v(context2, 2132020740), ECH.A0u(context2, 2132020741), hashSetA0x2, 12, true));
                }
                if (A07()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("presence.note.menu.inspectormenuitem.NoteInspectorMenuItemImplementation", "getContactMenuItem");
                    throw AnonymousClass001.A0R("context");
                }
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.graph.contactinfomenu.messagecontactmenuitem.MessageContactMenuItemImplementation", "getContactMenuItem");
                    arrayListA0u.add(AbstractC34247GEq.A00(this.A02));
                }
                if (A04()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.graph.contactinfomenu.rankinginspector.RankingInspectorMenuImplementation", "getContactMenuItem");
                    throw AnonymousClass001.A0R("getContactMenuItem");
                }
                while (arrayListA0u.size() < A00()) {
                    arrayListA0u.add(null);
                }
                return arrayListA0u;
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36328HOd
    public void Bxp(int i) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0A;
        c1ye.A05("messaging.graph.contactinfomenuitem.ContactInfoMenuItemInterfaceSpec", "onContactMenuItemSelected");
        try {
            try {
                try {
                    if (i == 1) {
                        if (A05()) {
                            ECG.A1K(c1ye, "onContactMenuItemSelected", atomicIntegerA15);
                            this.A0J.A00();
                            C18P.A18(c1ye);
                        }
                    } else if (i == 7) {
                        if (A06()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.graph.sharecontact.entrypoints.contactmenuitem.ShareContactMenuItemImplementation", "onContactMenuItemSelected");
                            this.A0K.A00();
                            C18P.A18(c1ye);
                        }
                    } else if (i == 8) {
                        if (A01()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.graph.contactinfomenu.hidecontactmenuitem.HideContactMenuItemImplementation", "onContactMenuItemSelected");
                            this.A0G.A00();
                            C18P.A18(c1ye);
                        }
                    } else if (i == 10) {
                        if (A08()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("presence.note.menu.reportmenuitem.ReportMenuItemImplementation", "onContactMenuItemSelected");
                            ReportMenuItemImplementation reportMenuItemImplementation = this.A0L;
                            FbUserSession fbUserSession = reportMenuItemImplementation.A02;
                            C81433qH c81433qH = (C81433qH) AbstractC29061Hl.A06(fbUserSession, 83211);
                            C1E6.A0D(new H8D(reportMenuItemImplementation, 7), ((C112695Px) C273318u.A05(reportMenuItemImplementation.A00, 82912)).A04(fbUserSession, reportMenuItemImplementation.A04, false));
                            C81433qH.A06(c81433qH, 13, 2);
                            C18P.A18(c1ye);
                        }
                    } else if (i == 12) {
                        if (A03()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.graph.contactinfomenu.mutestorymenuitem.MuteStoryMenuItemImplementation", "onContactMenuItemSelected");
                            MuteStoryMenuItemImplementation muteStoryMenuItemImplementation = this.A0I;
                            C57772iK c57772iK = (C57772iK) AbstractC29061Hl.A06(muteStoryMenuItemImplementation.A01, 99682);
                            UserKey userKey = muteStoryMenuItemImplementation.A02.A0n;
                            C24750yX.A0C(userKey);
                            c57772iK.A00(userKey);
                            C18P.A18(c1ye);
                        }
                    } else if (i == 16) {
                        if (A07()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("presence.note.menu.inspectormenuitem.NoteInspectorMenuItemImplementation", "onContactMenuItemSelected");
                        }
                    } else if (i == 2) {
                        if (A02()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.graph.contactinfomenu.messagecontactmenuitem.MessageContactMenuItemImplementation", "onContactMenuItemSelected");
                            this.A0H.A00();
                            C18P.A18(c1ye);
                        }
                    } else if (i == 18 && A04()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.graph.contactinfomenu.rankinginspector.RankingInspectorMenuImplementation", "onContactMenuItemSelected");
                        throw AnonymousClass001.A0R("onContactMenuItemSelected");
                    }
                } finally {
                    c1ye.A00();
                }
            } catch (Exception e) {
                throw e;
            }
        } catch (Throwable th) {
            C18P.A18(c1ye);
            throw th;
        }
    }
}
