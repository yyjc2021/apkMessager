package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.3lP */
/* loaded from: classes3.dex */
public final class C78823lP {
    public final C0M4 A01 = new C271818c(131075);
    public final ConcurrentMap A00 = new ConcurrentHashMap();

    @NeverInline
    public C78823lP() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:655:0x0554  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3lQ A00(FbUserSession fbUserSession, String str) {
        int i;
        C100044lm c100044lm;
        AbstractC89774Gq abstractC89774Gq;
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        C100044lm c100044lm2;
        AbstractC89774Gq abstractC89774Gq2;
        C100044lm c100044lm3;
        AbstractC89774Gq abstractC89774Gq3;
        int i5;
        String str2;
        Object c127365zK;
        ConcurrentMap concurrentMap = this.A00;
        C3lQ c3lQ = (C3lQ) concurrentMap.get(str);
        if (c3lQ != null) {
            return c3lQ;
        }
        C3lR c3lR = (C3lR) this.A01.get();
        C24750yX.A0G(str, 0);
        C24750yX.A0G(fbUserSession, 1);
        switch (str.hashCode()) {
            case -1984474062:
                if (str.equals(AbstractC165597oP.A00(214))) {
                    i = R.raw.sound_outgoing_sticker;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1982344876:
                if (str.equals("NS_BYE")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0h;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1981395918:
                if (str.equals("ephemeral_button_event_down")) {
                    i2 = R.raw.messenger_secret_conversations_expand_touch;
                    f2 = 0.1f;
                    c127365zK = new C127365zK(i2, f2, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1959926856:
                if (str.equals("m4_ax_send")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A02;
                    f = 0.12f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1893690558:
                if (str.equals("money_keypad_out")) {
                    i2 = R.raw.money_keypad_out;
                    f2 = 0.25f;
                    c127365zK = new C127365zK(i2, f2, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1859071649:
                if (str.equals(AbstractC165597oP.A00(233))) {
                    i2 = R.raw.voice_clip_timeout;
                    f2 = 0.07f;
                    c127365zK = new C127365zK(i2, f2, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1810555215:
                if (str.equals("TS_RED")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0v;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1752543486:
                if (str.equals("JP_PROMISE")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0a;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1713200983:
                if (str.equals("money_pay")) {
                    i2 = R.raw.money_pay;
                    f2 = 0.235f;
                    c127365zK = new C127365zK(i2, f2, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1690710689:
                if (str.equals("messagekid")) {
                    i3 = 2132030766;
                    i4 = R.raw.message_kid;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1676708500:
                if (str.equals("VIOLIN_SAD")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0w;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1663818052:
                if (str.equals("audio_clip_start")) {
                    i = R.raw.audio_clip_start;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1657530517:
                if (str.equals(AbstractC165597oP.A00(557))) {
                    i = R.raw.hot_like_timeout;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1645781593:
                if (str.equals("DRUM_TB")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0x;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1636204502:
                if (str.equals("DR_YOLO")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0Q;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1606828125:
                if (str.equals("doubleknock")) {
                    i3 = 2132030761;
                    i4 = R.raw.double_knock;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1517356240:
                if (str.equals(AbstractC93724aA.A00(1193))) {
                    i = R.raw.hot_like_cancel;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1511119490:
                if (str.equals("CRICKETS_SLOW")) {
                    c100044lm2 = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq2 = AbstractC92354Tm.A0N;
                    c127365zK = new M1P(abstractC89774Gq2, c100044lm2, 0.4f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1494521591:
                if (str.equals("singlepop")) {
                    i3 = 2132030777;
                    i4 = R.raw.single_pop;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1341825963:
                if (str.equals(C18M.A00(2056))) {
                    i = R.raw.sound_pull_down;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1323665194:
                if (str.equals("dreamy")) {
                    i3 = 2132030763;
                    i4 = R.raw.dreamy;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1236648864:
                if (str.equals("ringring")) {
                    i3 = 2132030775;
                    i4 = R.raw.ringring;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1227662293:
                if (str.equals(AbstractC165597oP.A00(189))) {
                    i = R.raw.hot_like_medium;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1162489657:
                if (str.equals("quickcam_image_take_and_send")) {
                    i = R.raw.camera_button_up_down;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1149009979:
                if (str.equals(AbstractC165597oP.A00(188))) {
                    i = R.raw.hot_like_large;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1142204015:
                if (str.equals("hot_like_small")) {
                    i = R.raw.hot_like_small;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1082154559:
                if (str.equals("fanfare")) {
                    i3 = 2132030764;
                    i4 = R.raw.fanfare;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1064901270:
                if (str.equals("JB_BOND")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0C;
                    f = 0.7f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -1010578843:
                if (str.equals("openup")) {
                    i3 = 2132030767;
                    i4 = R.raw.open_up;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -930826704:
                if (str.equals("ripple")) {
                    i3 = 2132030776;
                    i4 = R.raw.ripple;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -927337134:
                if (str.equals("outgoing_like_message")) {
                    i = R.raw.sound_like_outgoing;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -924000886:
                if (str.equals("CHEERS_FRIENDSGIVING")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0L;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -901890033:
                if (str.equals("sizzle")) {
                    i3 = 2132030778;
                    i4 = R.raw.sizzle;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -858798729:
                if (str.equals("typing")) {
                    i = R.raw.sound_typing;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -824614255:
                if (str.equals("blipbeeb")) {
                    i3 = 2132030757;
                    i4 = R.raw.blip_bleep;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -816921677:
                if (str.equals("PUNCHLINE_RIMSHOT")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0n;
                    f = 0.6f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -806135584:
                if (str.equals("doublepop")) {
                    i3 = 2132030762;
                    i4 = R.raw.double_pop;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -721131342:
                if (str.equals("LAUGH_EVIL")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0R;
                    f = 0.6f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -718381344:
                if (str.equals("image_code_activity_exit")) {
                    i2 = R.raw.image_code_activity_exit;
                    f2 = 0.06f;
                    c127365zK = new C127365zK(i2, f2, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -701784216:
                if (str.equals("zipzap")) {
                    i3 = 2132030784;
                    i4 = R.raw.zip_zap;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -688423009:
                if (str.equals("TROMBONE_WAH")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0y;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -688051441:
                if (str.equals("JB_SHAKEN")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0q;
                    f = 0.7f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -663554294:
                if (str.equals("JP_TREX")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0Z;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -640728104:
                if (str.equals("m4_ax_error")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A00;
                    f = 0.2f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -626399487:
                if (str.equals("S_FAVORITE_SCARY")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0o;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -574899145:
                if (str.equals("BR_EXCITEMENT")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0E;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -523338165:
                if (str.equals("STADIUM_CHEER")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0r;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -474234170:
                if (str.equals("orchestrahit")) {
                    i3 = 2132030768;
                    i4 = R.raw.orchestra_hit;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -464134759:
                if (str.equals("OR_GOOD")) {
                    c100044lm2 = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq2 = AbstractC92354Tm.A0W;
                    c127365zK = new M1P(abstractC89774Gq2, c100044lm2, 0.4f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -427916943:
                if (str.equals("KISS_CLASSIC")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0M;
                    f = 0.6f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -422595403:
                if (str.equals("incoming_payment_message")) {
                    i2 = R.raw.sound_money_received;
                    f2 = 0.25f;
                    c127365zK = new C127365zK(i2, f2, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -415190485:
                if (str.equals("rooms_countdown_timer_ended")) {
                    c100044lm3 = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq3 = AbstractC92354Tm.A04;
                    c127365zK = new M1P(abstractC89774Gq3, c100044lm3, 1.0f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -412699607:
                if (str.equals("seen_in_group")) {
                    i5 = R.raw.group_read;
                    c127365zK = new C127365zK(i5, 0.4f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -341289037:
                if (str.equals("resonate")) {
                    i3 = 2132030773;
                    i4 = R.raw.resonate;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -319005844:
                if (str.equals("AG_NEXT")) {
                    c100044lm2 = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq2 = AbstractC92354Tm.A07;
                    c127365zK = new M1P(abstractC89774Gq2, c100044lm2, 0.4f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -318883159:
                if (str.equals("AG_RING")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A06;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -306853771:
                if (str.equals("AIR_HORN_SA")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0s;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -304463509:
                if (str.equals("MARCH_MADNESS")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0d;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -242327420:
                str2 = "delivered";
                if (str.equals(str2)) {
                    i = R.raw.sound_sent;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -176144464:
                if (str.equals("PIE_FRIENDSGIVING")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0j;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -166967343:
                if (str.equals("KW_MORNING")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0b;
                    f = 0.6f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -135354752:
                if (str.equals("work_out_of_app_message")) {
                    i3 = 2132030770;
                    i4 = R.raw.work_out_of_app_new_message;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -119759350:
                if (str.equals("DK_ANOTHA_ONE")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0P;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -81857902:
                if (str.equals("vibration")) {
                    i3 = 2132030782;
                    i4 = R.raw.vibration;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -72569278:
                if (str.equals(AbstractC165597oP.A00(217))) {
                    i2 = R.raw.messenger_reactions_reveal_sd_v01;
                    f2 = 0.3f;
                    c127365zK = new C127365zK(i2, f2, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -50136839:
                if (str.equals(AbstractC165597oP.A00(187))) {
                    i = R.raw.hot_like_growing;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case -44237967:
                if (str.equals("reactions_select")) {
                    i2 = R.raw.messenger_reactions_land_sd_v01;
                    f2 = 0.5f;
                    c127365zK = new C127365zK(i2, f2, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 23075:
                if (str.equals("in_app_notification")) {
                    i5 = R.raw.in_app_notification;
                    c127365zK = new C127365zK(i5, 0.4f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 114595:
                if (str.equals("tap")) {
                    i3 = 2132030779;
                    i4 = R.raw.tap;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 2150461:
                if (str.equals("FART")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0U;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 2193179:
                if (str.equals("GOAT")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0V;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 3441010:
                if (str.equals("ping")) {
                    i3 = 2132030771;
                    i4 = R.raw.ping;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 3526267:
                if (str.equals("seen")) {
                    i = R.raw.sound_seen;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 3526536:
                if (str.equals("send")) {
                    i = R.raw.sound_send;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 3526552:
                str2 = "sent";
                if (str.equals(str2)) {
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 8400149:
                if (str.equals("ORCHESTRA_DRAMA")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0i;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 44183256:
                if (str.equals(AbstractC165597oP.A00(195))) {
                    i = R.raw.sound_like_incoming;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 72207969:
                if (str.equals("LAUGH")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0O;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 93745868:
                if (str.equals("birde")) {
                    i3 = 2132030755;
                    i4 = R.raw.birdie;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 93826904:
                if (str.equals("bling")) {
                    i3 = 2132030756;
                    i4 = R.raw.bling;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 94631228:
                if (str.equals("chime")) {
                    i3 = 2132030758;
                    i4 = R.raw.chime;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 99162322:
                if (str.equals("hello")) {
                    i3 = 2132030765;
                    i4 = R.raw.hello;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 107027353:
                if (str.equals("pulse")) {
                    i3 = 2132030772;
                    i4 = R.raw.pulse;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 117085965:
                if (str.equals("MC_ALL_I_WANT")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0e;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 126882522:
                if (str.equals(AbstractC165597oP.A00(193))) {
                    i = R.raw.incoming_hotlike_med;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 249818051:
                if (str.equals("FF_FAMILY")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0S;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 281049394:
                if (str.equals("KR_OHNO")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0c;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 403043831:
                if (str.equals("BM_FINESSE")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0J;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 440232019:
                if (str.equals(AbstractC165597oP.A00(231))) {
                    i = R.raw.video_clip_send;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 460181642:
                if (str.equals("CB_MACARONI")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0K;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 511402622:
                if (str.equals("BE_STOP")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A09;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 529679036:
                if (str.equals("J_BELIEVING")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0Y;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 607549191:
                if (str.equals("FF_QUARTER_MILE")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0T;
                    f = 0.6f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 747527079:
                if (str.equals("m4_ax_receive_3")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A01;
                    f = 0.18f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 751069732:
                if (str.equals("AS_CRAZY")) {
                    c100044lm2 = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq2 = AbstractC92354Tm.A08;
                    c127365zK = new M1P(abstractC89774Gq2, c100044lm2, 0.4f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 751549073:
                if (str.equals("babygiggle")) {
                    i3 = 2132030754;
                    i4 = R.raw.baby_giggle;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 756931093:
                if (str.equals("meta_ai_voice_inactive")) {
                    c100044lm3 = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq3 = AbstractC33640Fsz.A0B;
                    c127365zK = new M1P(abstractC89774Gq3, c100044lm3, 1.0f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 762725623:
                if (str.equals("video_clip_start")) {
                    i = R.raw.video_clip_start;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 798073851:
                if (str.equals("outgoing_payment_message")) {
                    i2 = R.raw.sound_money_sent;
                    f2 = 0.2f;
                    c127365zK = new C127365zK(i2, f2, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 901835663:
                if (str.equals("triple pop")) {
                    i3 = 2132030781;
                    i4 = R.raw.triple_pop;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 904670793:
                if (str.equals(AbstractC165597oP.A00(153))) {
                    i = R.raw.clip_cancel;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 912086801:
                if (str.equals("BS_OOPS")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0H;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 923335610:
                if (str.equals("BR_ENTERTAINED")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0G;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 933623332:
                if (str.equals("BR_FLAWLESS")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0F;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 982277936:
                if (str.equals("meta_ai_voice_active")) {
                    c100044lm3 = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq3 = AbstractC33640Fsz.A0A;
                    c127365zK = new M1P(abstractC89774Gq3, c100044lm3, 1.0f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1074674446:
                if (str.equals("DR_BIRTHDAY")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0g;
                    f = 0.6f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1089823980:
                if (str.equals(AbstractC165597oP.A00(196))) {
                    i = R.raw.sound_incoming_sticker;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1206458640:
                if (str.equals("rimshot")) {
                    i3 = 2132030774;
                    i4 = R.raw.rimshot;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1257060314:
                if (str.equals("50_CLUB")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A05;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1316697938:
                if (str.equals("whistle")) {
                    i3 = 2132030783;
                    i4 = R.raw.whistle;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1365506962:
                if (str.equals(AbstractC165597oP.A00(194))) {
                    i2 = R.raw.incoming_hotlike_low;
                    f2 = 0.3f;
                    c127365zK = new C127365zK(i2, f2, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1452022948:
                if (str.equals("MB_LIKE_CHRISTMAS")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0f;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1472422283:
                if (str.equals("composer_p2p_selected")) {
                    i2 = R.raw.orca_composer_p2p_selected;
                    f2 = 0.06f;
                    c127365zK = new C127365zK(i2, f2, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1508251255:
                if (str.equals("ephemeral_button_event_release")) {
                    i2 = R.raw.messenger_secret_conversations_expand_release;
                    f2 = 0.1f;
                    c127365zK = new C127365zK(i2, f2, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1527476959:
                if (str.equals("GS_HOLLA_BACK")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0X;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1587166420:
                if (str.equals("Q_BOHEMIAN_RHAPSODY")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0l;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1607299480:
                if (str.equals("BR_DRAMA")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0D;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1669469774:
                if (str.equals("RB_FRIDAY")) {
                    c100044lm2 = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq2 = AbstractC92354Tm.A0m;
                    c127365zK = new M1P(abstractC89774Gq2, c100044lm2, 0.4f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1710341404:
                if (str.equals("HAPPY_BIRTHDAY")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0A;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1735826397:
                if (str.equals("VM_TRANSITION")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0z;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1743276690:
                if (str.equals("out_of_app_message")) {
                    i3 = 2132030769;
                    i4 = R.raw.new_message;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1832029684:
                if (str.equals("dogbark")) {
                    i3 = 2132030760;
                    i4 = R.raw.dog_bark;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1843041687:
                if (str.equals("ST_FRIENDS")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0u;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1856083773:
                if (str.equals("ST_CODE_RED")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0t;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1879351795:
                if (str.equals("PM_CONGRATULATIONS")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0k;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1885977070:
                if (str.equals("audio_clip_send")) {
                    i = R.raw.audio_clip_send;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1887606980:
                if (str.equals("composer_tab_selected")) {
                    i = R.raw.orca_composer_tab_selected;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1890058214:
                if (str.equals("BNN_COOL")) {
                    c100044lm = (C100044lm) C273418w.A0D(c3lR.A01);
                    abstractC89774Gq = AbstractC92354Tm.A0I;
                    f = 0.5f;
                    c127365zK = new M1P(abstractC89774Gq, c100044lm, f);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 1936513698:
                if (str.equals("crickets")) {
                    i3 = 2132030759;
                    i4 = R.raw.crickets;
                    c127365zK = new C78833lS(i3, i4);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 2017122993:
                if (str.equals("money_keypad_in")) {
                    i2 = R.raw.money_keypad_in;
                    f2 = 0.25f;
                    c127365zK = new C127365zK(i2, f2, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 2078561192:
                if (str.equals("rtc_incoming_call_ringtone")) {
                    i = R.raw.rtc_hi_ringtone;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
            case 2093997097:
                if (!str.equals("page_new_message_push_notification")) {
                    C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                    c127365zK = AbstractC47515Mjc.A00;
                    break;
                } else {
                    c127365zK = C3lR.A00(fbUserSession, AbstractC92354Tm.A03, c3lR);
                    break;
                }
            case 2136780230:
                if (str.equals(AbstractC165597oP.A00(192))) {
                    i = R.raw.incoming_hotlike_large;
                    c127365zK = new C127365zK(i, 1.0f, 0);
                    break;
                }
                C18960nH.A0D(C78823lP.class, "Unable to make descriptor! (%s)", str);
                c127365zK = AbstractC47515Mjc.A00;
                break;
        }
        concurrentMap.putIfAbsent(str, c127365zK);
        return (C3lQ) concurrentMap.get(str);
    }

    public String A01(Context context) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        Uri uriA01 = A00(C1BN.A06(interfaceC90234Iy), "out_of_app_message").A01(context);
        if (uriA01 == null) {
            return null;
        }
        return uriA01.toString();
    }
}
