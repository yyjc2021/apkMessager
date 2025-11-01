package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.plugins.contactinfomenu.audiocallcontactmenuitem.AudioCallContactMenuItemImplementation;
import com.facebook.messaging.graph.plugins.contactinfomenu.blockcontactmenuitem.BlockContactMenuItemImplementation;
import com.facebook.messaging.graph.plugins.contactinfomenu.messagecontactmenuitem.MessageContactMenuItemImplementation;
import com.facebook.messaging.graph.plugins.contactinfomenu.reportcontactmenuitem.ReportContactMenuItemImplementation;
import com.facebook.messaging.graph.plugins.contactinfomenu.videochatcontactmenuitem.VideoChatContactMenuItemImplementation;
import com.facebook.messaging.graph.plugins.contactinfomenu.viewprofilecontactmenuitem.ViewProfileContactMenuItemImplementation;
import com.facebook.messaging.graph.plugins.sharecontact.entrypoints.contactmenuitem.ShareContactMenuItemImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GeB */
/* loaded from: classes7.dex */
public final class C34718GeB implements InterfaceC36328HOd {
    public int A00;
    public Context A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C4H2 A04;
    public C33758FvC A05;
    public C48U A06;
    public MontageBucketPreview A07;
    public C1YE A08;
    public GBI A09;
    public Note A0A;
    public User A0B;
    public boolean A0C;
    public AudioCallContactMenuItemImplementation A0D;
    public BlockContactMenuItemImplementation A0E;
    public MessageContactMenuItemImplementation A0F;
    public ReportContactMenuItemImplementation A0G;
    public VideoChatContactMenuItemImplementation A0H;
    public ViewProfileContactMenuItemImplementation A0I;
    public ShareContactMenuItemImplementation A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    private int A00() {
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A06() ? 1 : 0);
            int i3 = A1N;
            if (A07()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A03()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A01()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A05()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A02()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A04()) {
                i8 = i7 + 1;
            }
            this.A00 = i8;
            i2 = i8;
        }
        return i2;
    }

    private boolean A01() {
        Boolean boolBZU;
        if (this.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.graph.contactinfomenu.audiocallcontactmenuitem.AudioCallContactMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.contactinfomenu.GraphContactinfomenuKillSwitch")) == null) ? GHJ.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        User user = this.A0B;
                        FbUserSession fbUserSession = this.A03;
                        AbstractC93764aE.A0j(1, context, user, fbUserSession);
                        AudioCallContactMenuItemImplementation audioCallContactMenuItemImplementation = new AudioCallContactMenuItemImplementation();
                        audioCallContactMenuItemImplementation.A00 = context;
                        audioCallContactMenuItemImplementation.A03 = user;
                        audioCallContactMenuItemImplementation.A01 = fbUserSession;
                        audioCallContactMenuItemImplementation.A02 = C273318u.A00(67952);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0D = audioCallContactMenuItemImplementation;
                        this.A0K = C1Y5.A02;
                    } else {
                        this.A0K = C1Y5.A03;
                    }
                } catch (Exception e) {
                    this.A0K = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0K != C1Y5.A03;
    }

    private boolean A02() {
        Boolean boolBZU;
        if (this.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.graph.contactinfomenu.blockcontactmenuitem.BlockContactMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.contactinfomenu.GraphContactinfomenuKillSwitch")) == null) ? GHJ.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        User user = this.A0B;
                        C0X0 c0x0 = this.A02;
                        FbUserSession fbUserSession = this.A03;
                        C18Q.A0J(1, context, user, c0x0, fbUserSession);
                        BlockContactMenuItemImplementation blockContactMenuItemImplementation = new BlockContactMenuItemImplementation();
                        blockContactMenuItemImplementation.A00 = context;
                        blockContactMenuItemImplementation.A04 = user;
                        blockContactMenuItemImplementation.A01 = c0x0;
                        blockContactMenuItemImplementation.A02 = fbUserSession;
                        blockContactMenuItemImplementation.A03 = C273318u.A01(context, 99573);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0E = blockContactMenuItemImplementation;
                        this.A0L = C1Y5.A02;
                    } else {
                        this.A0L = C1Y5.A03;
                    }
                } catch (Exception e) {
                    this.A0L = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0L != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x005c A[Catch: Exception -> 0x0061, all -> 0x0067, TRY_LEAVE, TryCatch #1 {Exception -> 0x0061, blocks: (B:36:0x0012, B:38:0x0016, B:40:0x001c, B:43:0x0027, B:45:0x0033, B:47:0x0055, B:48:0x005c, B:41:0x0021), top: B:60:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        Boolean boolBZU;
        if (this.A0M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.graph.contactinfomenu.messagecontactmenuitem.MessageContactMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.contactinfomenu.GraphContactinfomenuKillSwitch")) == null) ? GHJ.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A03;
                        if (AbstractC34247GEq.A01(fbUserSession, this.A07, this.A0C)) {
                            Context context = this.A01;
                            User user = this.A0B;
                            C33758FvC c33758FvC = this.A05;
                            AbstractC165637oT.A1P(context, user, fbUserSession);
                            MessageContactMenuItemImplementation messageContactMenuItemImplementation = new MessageContactMenuItemImplementation();
                            messageContactMenuItemImplementation.A00 = context;
                            messageContactMenuItemImplementation.A04 = user;
                            messageContactMenuItemImplementation.A03 = c33758FvC;
                            messageContactMenuItemImplementation.A01 = fbUserSession;
                            messageContactMenuItemImplementation.A02 = C27791Ba.A00(context, 68269);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0F = messageContactMenuItemImplementation;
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

    private boolean A04() {
        Boolean boolBZU;
        if (this.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.graph.contactinfomenu.reportcontactmenuitem.ReportContactMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.contactinfomenu.GraphContactinfomenuKillSwitch")) == null) ? GHJ.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        User user = this.A0B;
                        C0X0 c0x0 = this.A02;
                        FbUserSession fbUserSession = this.A03;
                        C18Q.A0J(1, context, user, c0x0, fbUserSession);
                        ReportContactMenuItemImplementation reportContactMenuItemImplementation = new ReportContactMenuItemImplementation();
                        reportContactMenuItemImplementation.A00 = context;
                        reportContactMenuItemImplementation.A07 = user;
                        reportContactMenuItemImplementation.A01 = c0x0;
                        reportContactMenuItemImplementation.A02 = fbUserSession;
                        reportContactMenuItemImplementation.A06 = ECG.A0P(context);
                        reportContactMenuItemImplementation.A04 = C273318u.A01(context, 65696);
                        reportContactMenuItemImplementation.A05 = C273318u.A00(67969);
                        reportContactMenuItemImplementation.A03 = AbstractC29061Hl.A02(fbUserSession, 16671);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0G = reportContactMenuItemImplementation;
                        this.A0N = C1Y5.A02;
                    } else {
                        this.A0N = C1Y5.A03;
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

    private boolean A05() {
        Boolean boolBZU;
        if (this.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.graph.contactinfomenu.videochatcontactmenuitem.VideoChatContactMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.contactinfomenu.GraphContactinfomenuKillSwitch")) == null) ? GHJ.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        User user = this.A0B;
                        FbUserSession fbUserSession = this.A03;
                        AbstractC93764aE.A0j(1, context, user, fbUserSession);
                        VideoChatContactMenuItemImplementation videoChatContactMenuItemImplementation = new VideoChatContactMenuItemImplementation();
                        videoChatContactMenuItemImplementation.A00 = context;
                        videoChatContactMenuItemImplementation.A03 = user;
                        videoChatContactMenuItemImplementation.A01 = fbUserSession;
                        videoChatContactMenuItemImplementation.A02 = C273318u.A00(67952);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0H = videoChatContactMenuItemImplementation;
                        this.A0O = C1Y5.A02;
                    } else {
                        this.A0O = C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:45:0x0042 A[Catch: Exception -> 0x0047, all -> 0x004d, TRY_LEAVE, TryCatch #0 {Exception -> 0x0047, blocks: (B:35:0x0012, B:37:0x0016, B:39:0x001c, B:42:0x0027, B:44:0x0031, B:45:0x0042, B:40:0x0021), top: B:57:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        Boolean boolBZU;
        if (this.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.graph.contactinfomenu.viewprofilecontactmenuitem.ViewProfileContactMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.contactinfomenu.GraphContactinfomenuKillSwitch")) == null) ? GHJ.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A03;
                        User user = this.A0B;
                        if (AbstractC34248GEr.A01(user)) {
                            this.A0I = AbstractC33092Fjo.A00(this.A01, this.A02, fbUserSession, this.A09, user);
                            this.A0P = C1Y5.A02;
                        } else {
                            this.A0P = C1Y5.A03;
                        }
                    }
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

    /* JADX WARN: Removed duplicated region for block: B:55:0x0054 A[Catch: Exception -> 0x0059, all -> 0x005f, TRY_LEAVE, TryCatch #0 {Exception -> 0x0059, blocks: (B:40:0x0016, B:42:0x001a, B:44:0x0020, B:52:0x003a, B:54:0x0044, B:55:0x0054, B:45:0x0025, B:47:0x002b, B:49:0x002f, B:50:0x0034), top: B:67:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = AbstractC165597oP.A00(11);
            c1ye.A02("messaging.graph.sharecontact.entrypoints.contactmenuitem.ShareContactMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47572Mkc.A00 != i || (bool = AbstractC47572Mkc.A01) == null) ? AbstractC47572Mkc.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        User user = this.A0B;
                        FbUserSession fbUserSession = this.A03;
                        if (AbstractC34249GEs.A01(fbUserSession, user)) {
                            this.A0J = new ShareContactMenuItemImplementation(this.A01, fbUserSession, this.A09, user);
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

    @Override // p000X.InterfaceC36328HOd
    public ArrayList Ag9() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.graph.contactinfomenuitem.ContactInfoMenuItemInterfaceSpec", "getContactMenuItem");
        try {
            ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
            if (A06()) {
                ECG.A1K(c1ye, "getContactMenuItem", atomicIntegerA15);
                try {
                    try {
                        arrayListA0u.add(AbstractC34248GEr.A00(this.A01, this.A0B));
                        C18P.A18(c1ye);
                    } finally {
                        C18P.A18(c1ye);
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
            if (A07()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.graph.sharecontact.entrypoints.contactmenuitem.ShareContactMenuItemImplementation", "getContactMenuItem");
                arrayListA0u.add(AbstractC34249GEs.A00(this.A01));
                C18P.A18(c1ye);
            }
            if (A03()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.graph.contactinfomenu.messagecontactmenuitem.MessageContactMenuItemImplementation", "getContactMenuItem");
                arrayListA0u.add(AbstractC34247GEq.A00(this.A01));
                C18P.A18(c1ye);
            }
            if (A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.graph.contactinfomenu.audiocallcontactmenuitem.AudioCallContactMenuItemImplementation", "getContactMenuItem");
                Context context = this.A01;
                HashSet hashSetA13 = ECH.A13(context, 0);
                String strA0u = ECH.A0u(context, 2132020734);
                arrayListA0u.add(new C34219GDc(EnumC34131dQ.A5X, ECH.A0v(context, 2132020733), strA0u, AbstractC93764aE.A0e("icon", hashSetA13, hashSetA13), 3, false));
                C18P.A18(c1ye);
            }
            if (A05()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.graph.contactinfomenu.videochatcontactmenuitem.VideoChatContactMenuItemImplementation", "getContactMenuItem");
                Context context2 = this.A01;
                HashSet hashSetA132 = ECH.A13(context2, 0);
                String strA0u2 = ECH.A0u(context2, 2132020746);
                arrayListA0u.add(new C34219GDc(EnumC34131dQ.A1U, ECH.A0v(context2, 2132020745), strA0u2, AbstractC93764aE.A0e("icon", hashSetA132, hashSetA132), 4, false));
                C18P.A18(c1ye);
            }
            if (A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.graph.contactinfomenu.blockcontactmenuitem.BlockContactMenuItemImplementation", "getContactMenuItem");
                Context context3 = this.A01;
                HashSet hashSetA133 = ECH.A13(context3, 0);
                String strA0u3 = ECH.A0u(context3, 2132020748);
                arrayListA0u.add(new C34219GDc(EnumC34131dQ.A16, ECH.A0v(context3, 2132020735), strA0u3, AbstractC93764aE.A0e("icon", hashSetA133, hashSetA133), 5, true));
                C18P.A18(c1ye);
            }
            if (A04()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.graph.contactinfomenu.reportcontactmenuitem.ReportContactMenuItemImplementation", "getContactMenuItem");
                Context context4 = this.A01;
                HashSet hashSetA134 = ECH.A13(context4, 0);
                String strA0u4 = ECH.A0u(context4, 2132020744);
                arrayListA0u.add(new C34219GDc(EnumC34131dQ.A1h, ECH.A0v(context4, 2132020743), strA0u4, AbstractC93764aE.A0e("icon", hashSetA134, hashSetA134), 6, true));
            }
            while (arrayListA0u.size() < A00()) {
                arrayListA0u.add(null);
            }
            return arrayListA0u;
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x016b A[Catch: Exception -> 0x0188, all -> 0x018a, TRY_LEAVE, TryCatch #0 {Exception -> 0x0188, blocks: (B:73:0x001e, B:79:0x0036, B:85:0x004e, B:91:0x0066, B:98:0x00ee, B:97:0x00b3, B:104:0x0104, B:110:0x012d, B:112:0x0141, B:114:0x014d, B:116:0x015f, B:117:0x016b, B:119:0x0183, B:120:0x0187), top: B:131:0x0013, outer: #1 }] */
    @Override // p000X.InterfaceC36328HOd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bxp(int i) {
        FbUserSession fbUserSession;
        AnonymousClass463 anonymousClass463;
        Context context;
        C9UY c9uy;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.graph.contactinfomenuitem.ContactInfoMenuItemInterfaceSpec", "onContactMenuItemSelected");
        try {
            try {
                try {
                    if (i == 1) {
                        if (A06()) {
                            ECG.A1K(c1ye, "onContactMenuItemSelected", atomicIntegerA15);
                            this.A0I.A00();
                            C18P.A18(c1ye);
                        }
                    } else if (i == 7) {
                        if (A07()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.graph.sharecontact.entrypoints.contactmenuitem.ShareContactMenuItemImplementation", "onContactMenuItemSelected");
                            this.A0J.A00();
                            C18P.A18(c1ye);
                        }
                    } else if (i != 2) {
                        if (i == 3) {
                            if (A01()) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.graph.contactinfomenu.audiocallcontactmenuitem.AudioCallContactMenuItemImplementation", "onContactMenuItemSelected");
                                AudioCallContactMenuItemImplementation audioCallContactMenuItemImplementation = this.A0D;
                                ((C8BK) C273418w.A0D(audioCallContactMenuItemImplementation.A02)).A00(null, "contact_manager_audio");
                                fbUserSession = audioCallContactMenuItemImplementation.A01;
                                anonymousClass463 = (AnonymousClass463) AbstractC29061Hl.A06(fbUserSession, 66124);
                                long jA0B = AbstractC22358AkJ.A0B(audioCallContactMenuItemImplementation.A03);
                                ThreadKey threadKeyA0P = ECI.A0P(fbUserSession, jA0B);
                                context = audioCallContactMenuItemImplementation.A00;
                                c9uy = new C9UY(threadKeyA0P, null, C18O.A0e(), "contact_info_menu_audio", null, "messenger_contact_list", null, jA0B, false, true, false, false);
                                anonymousClass463.A0F(context, fbUserSession, c9uy);
                            }
                        } else if (i == 4) {
                            if (A05()) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.graph.contactinfomenu.videochatcontactmenuitem.VideoChatContactMenuItemImplementation", "onContactMenuItemSelected");
                                VideoChatContactMenuItemImplementation videoChatContactMenuItemImplementation = this.A0H;
                                ((C8BK) C273418w.A0D(videoChatContactMenuItemImplementation.A02)).A00(null, "contact_manager_video");
                                fbUserSession = videoChatContactMenuItemImplementation.A01;
                                anonymousClass463 = (AnonymousClass463) AbstractC29061Hl.A06(fbUserSession, 66124);
                                long jA0B2 = AbstractC22358AkJ.A0B(videoChatContactMenuItemImplementation.A03);
                                ThreadKey threadKeyA0P2 = ECI.A0P(fbUserSession, jA0B2);
                                context = videoChatContactMenuItemImplementation.A00;
                                c9uy = new C9UY(threadKeyA0P2, null, C18O.A0e(), "contact_info_menu_video", null, "messenger_contact_list", null, jA0B2, true, true, false, false);
                                anonymousClass463.A0F(context, fbUserSession, c9uy);
                            }
                        } else if (i == 5) {
                            if (A02()) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.graph.contactinfomenu.blockcontactmenuitem.BlockContactMenuItemImplementation", "onContactMenuItemSelected");
                                BlockContactMenuItemImplementation blockContactMenuItemImplementation = this.A0E;
                                C34424GQq c34424GQq = (C34424GQq) C273418w.A0D(blockContactMenuItemImplementation.A03);
                                FbUserSession fbUserSession2 = blockContactMenuItemImplementation.A02;
                                User user = blockContactMenuItemImplementation.A04;
                                c34424GQq.A09(blockContactMenuItemImplementation.A01, fbUserSession2, FNA.A08, EnumC32502FMu.A05, user);
                            }
                        } else if (i == 6 && A04()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.graph.contactinfomenu.reportcontactmenuitem.ReportContactMenuItemImplementation", "onContactMenuItemSelected");
                            ReportContactMenuItemImplementation reportContactMenuItemImplementation = this.A0G;
                            ThreadKey threadKeyA02 = ECH.A0N(reportContactMenuItemImplementation.A06).A02(AbstractC22358AkJ.A0B(reportContactMenuItemImplementation.A07));
                            if (threadKeyA02 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            ThreadSummary threadSummaryA0p = ECF.A0p(threadKeyA02, C273418w.A0D(reportContactMenuItemImplementation.A03));
                            if (threadSummaryA0p != null) {
                                C113325Ti c113325Ti = (C113325Ti) C273418w.A0D(reportContactMenuItemImplementation.A05);
                                FbUserSession fbUserSession3 = reportContactMenuItemImplementation.A02;
                                EnumC113335Tj enumC113335TjA00 = c113325Ti.A00(fbUserSession3, threadSummaryA0p, C0RG.A00);
                                if (enumC113335TjA00 != null) {
                                    ECH.A0J(reportContactMenuItemImplementation.A04).D9z(reportContactMenuItemImplementation.A01, fbUserSession3, enumC113335TjA00, threadSummaryA0p);
                                } else {
                                    HRJ hrjA0J = ECH.A0J(reportContactMenuItemImplementation.A04);
                                    FbUserSession fbUserSession4 = reportContactMenuItemImplementation.A02;
                                    C0X0 c0x0 = reportContactMenuItemImplementation.A01;
                                    C24750yX.A0I(fbUserSession4, c0x0);
                                    ((C135276Vx) hrjA0J).D9t(c0x0, fbUserSession4, threadKeyA02, threadSummaryA0p, EnumC113315Th.A0M);
                                }
                            }
                        }
                        C18P.A18(c1ye);
                    } else if (A03()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.graph.contactinfomenu.messagecontactmenuitem.MessageContactMenuItemImplementation", "onContactMenuItemSelected");
                        this.A0F.A00();
                        C18P.A18(c1ye);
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
