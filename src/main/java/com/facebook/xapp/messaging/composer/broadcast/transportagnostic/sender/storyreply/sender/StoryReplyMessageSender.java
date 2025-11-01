package com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.storyreply.sender;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.storyreply.model.Story;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import p000X.AbstractC22364AkP;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.BTP;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0C4;
import p000X.C0K4;
import p000X.C18P;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C29675DwU;
import p000X.C2CD;
import p000X.C32937FfT;
import p000X.C37781kC;
import p000X.C41739Jmk;
import p000X.C43307Kcp;
import p000X.C46119Lqo;
import p000X.GM2;
import p000X.InterfaceC09350Kg;
import p000X.J0Z;
import p000X.J2X;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class StoryReplyMessageSender {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C0K4 A06;

    public StoryReplyMessageSender(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 65700);
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 66406);
        C273318u.A01(context, 99412);
        this.A02 = C273318u.A01(context, 101086);
        this.A05 = C273318u.A01(context, 100899);
        C273318u.A01(context, 69377);
        this.A06 = AnonymousClass016.A01(new C29675DwU(this, 36));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(Sticker sticker, StoryReplyMessageSender storyReplyMessageSender, InterfaceC09350Kg interfaceC09350Kg) {
        C43307Kcp c43307Kcp;
        if (C43307Kcp.A01(9, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(storyReplyMessageSender, interfaceC09350Kg, 9);
            }
        }
        Object objA00 = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C32937FfT c32937FfT = (C32937FfT) C273418w.A0D(storyReplyMessageSender.A05);
            FbUserSession fbUserSession = storyReplyMessageSender.A01;
            c43307Kcp.A01 = storyReplyMessageSender;
            c43307Kcp.A00 = 1;
            objA00 = c32937FfT.A00(fbUserSession, sticker, c43307Kcp, false);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            storyReplyMessageSender = (StoryReplyMessageSender) c43307Kcp.A01;
            C0AX.A01(objA00);
        }
        C46119Lqo c46119Lqo = (C46119Lqo) objA00;
        if (c46119Lqo == null) {
            return null;
        }
        GM2.A00(Bitmap.CompressFormat.JPEG, (Bitmap) c46119Lqo.A00, (C37781kC) C273418w.A0D(storyReplyMessageSender.A04), 100);
        J2X j2x = new J2X();
        j2x.A00 = c46119Lqo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j2x;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(StoryReplyMessageSender storyReplyMessageSender, Story story, InterfaceC09350Kg interfaceC09350Kg) {
        C43307Kcp c43307Kcp;
        String str;
        BTP btp;
        Bitmap bitmap;
        Bitmap bitmap2;
        if (C43307Kcp.A01(10, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(storyReplyMessageSender, interfaceC09350Kg, 10);
            }
        }
        Object objA01 = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        Bitmap bitmap3 = null;
        if (i2 == 0) {
            C0AX.A01(objA01);
            Photo photo = story.A00;
            if ((photo != null && (str = photo.A0G) != null && str.length() != 0) || (photo != null && (str = photo.A0H) != null)) {
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(str);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 != null) {
                    C41739Jmk c41739Jmk = (C41739Jmk) C273418w.A0D(storyReplyMessageSender.A02);
                    C2CD c2cdA0J = AbstractC22364AkP.A0J(uriA04);
                    c43307Kcp.A01 = storyReplyMessageSender;
                    c43307Kcp.A00 = 1;
                    objA01 = c41739Jmk.A01(c2cdA0J, c43307Kcp);
                    if (objA01 == c0ay) {
                        return c0ay;
                    }
                }
            }
            btp = null;
            GM2.A00(Bitmap.CompressFormat.JPEG, bitmap3, (C37781kC) C273418w.A0D(storyReplyMessageSender.A04), 100);
            if (((btp != null || btp.A02 == null) && btp == null) || (bitmap2 = (Bitmap) btp.A00) == null) {
                if (btp != null) {
                }
                J0Z j0z = new J0Z();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j0z;
            }
            bitmap2.getHeight();
            bitmap = (Bitmap) btp.A00;
            if (bitmap != null) {
                bitmap.getWidth();
            }
            J0Z j0z2 = new J0Z();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return j0z2;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        storyReplyMessageSender = (StoryReplyMessageSender) c43307Kcp.A01;
        C0AX.A01(objA01);
        btp = (BTP) objA01;
        if (btp != null) {
            bitmap3 = (Bitmap) btp.A00;
        }
        GM2.A00(Bitmap.CompressFormat.JPEG, bitmap3, (C37781kC) C273418w.A0D(storyReplyMessageSender.A04), 100);
        if (btp != null) {
            if (btp != null) {
                bitmap = (Bitmap) btp.A00;
                if (bitmap != null) {
                }
            }
        } else if (btp != null) {
        }
        J0Z j0z22 = new J0Z();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j0z22;
    }
}
