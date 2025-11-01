package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.messaging.channels.pause.model.PauseDuration;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.communitynotificationsettings.fragment.MuteCommunityNotificationDialogFragment;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.AbstractList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes7.dex */
public final class GTZ implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1758$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public GTZ(int i, Object obj, Object obj2, Object obj3) {
        this.f1758$t = i;
        this.A02 = obj2;
        this.A01 = obj3;
        this.A00 = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:202:0x013b, code lost:
    
        if (r6.equals("thread_details") == false) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0145, code lost:
    
        if (r6.equals("thread_settings") != false) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0147, code lost:
    
        p000X.C273418w.A0G(r4.A03);
        r6 = r4.A00;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:294:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:298:? A[RETURN, SYNTHETIC] */
    @Override // android.content.DialogInterface.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(DialogInterface dialogInterface, int i) throws NumberFormatException {
        long j;
        Long lValueOf;
        TriState triState;
        HashSet hashSetA0x;
        EnumC32449FKr enumC32449FKr;
        FbUserSession fbUserSession;
        GBJ gbj;
        BTR btr;
        Integer num;
        switch (this.f1758$t) {
            case 0:
                C34421GQn c34421GQn = (C34421GQn) C273418w.A0D(((C34411GQb) this.A02).A05);
                Message message = (Message) this.A01;
                c34421GQn.A03(C0RG.A06, message != null ? message.A1f : null, null, true);
                dialogInterface.cancel();
                return;
            case 1:
                GS6.A03((GS6) this.A01, (ThreadSummary) this.A02, "cancel_button", "cancel_leave_chat", "leave_chat_options", "thread_settings");
                if (dialogInterface == null) {
                    dialogInterface.dismiss();
                    return;
                }
                return;
            case 2:
                C24750yX.A0K(dialogInterface, "null cannot be cast to non-null type androidx.appcompat.app.AlertDialog");
                int checkedItemPosition = ((DialogInterfaceC37358Hog) dialogInterface).A00.A0N.getCheckedItemPosition();
                MuteCommunityNotificationDialogFragment muteCommunityNotificationDialogFragment = (MuteCommunityNotificationDialogFragment) this.A02;
                muteCommunityNotificationDialogFragment.A00 = checkedItemPosition;
                int i2 = ((IFC) ((List) this.A01).get(checkedItemPosition)).A00;
                if (i2 == 0) {
                    j = 86400000;
                } else if (i2 == 1) {
                    j = 604800000;
                } else {
                    if (i2 != 2) {
                        lValueOf = null;
                        if (muteCommunityNotificationDialogFragment.A04 == null) {
                            GDW gdw = (GDW) C273418w.A0D(muteCommunityNotificationDialogFragment.A09);
                            FbUserSession fbUserSession2 = muteCommunityNotificationDialogFragment.A01;
                            if (fbUserSession2 == null) {
                                C18N.A1A();
                                throw C0RU.createAndThrow();
                            }
                            Context context = (Context) this.A00;
                            Long l = muteCommunityNotificationDialogFragment.A04;
                            if (l == null) {
                                throw AnonymousClass001.A0O();
                            }
                            gdw.A02(context, fbUserSession2, new C31747Erm(lValueOf != null ? new Date(C273418w.A00(gdw.A00) + lValueOf.longValue()) : null, true), new C29673DwS(muteCommunityNotificationDialogFragment, 44), l.longValue());
                        } else {
                            InterfaceC36429HSj interfaceC36429HSj = muteCommunityNotificationDialogFragment.A02;
                            if (interfaceC36429HSj != null) {
                                interfaceC36429HSj.CGd();
                            }
                        }
                        C33727Fuc c33727Fuc = (C33727Fuc) C273418w.A0D(muteCommunityNotificationDialogFragment.A08);
                        ThreadKey threadKey = muteCommunityNotificationDialogFragment.A03;
                        AbstractC22357AkI.A0S(c33727Fuc.A00).A03(new CommunityMessagingLoggerModel(null, null, threadKey == null ? C18O.A0g(threadKey) : null, muteCommunityNotificationDialogFragment.A05, null, null, "community_notif_setting", "messenger", "community_level_mute_all_notif", null, null, AbstractC33030Fii.A00(i2)));
                        return;
                    }
                    j = 2592000000L;
                }
                lValueOf = Long.valueOf(j);
                if (muteCommunityNotificationDialogFragment.A04 == null) {
                }
                C33727Fuc c33727Fuc2 = (C33727Fuc) C273418w.A0D(muteCommunityNotificationDialogFragment.A08);
                ThreadKey threadKey2 = muteCommunityNotificationDialogFragment.A03;
                AbstractC22357AkI.A0S(c33727Fuc2.A00).A03(new CommunityMessagingLoggerModel(null, null, threadKey2 == null ? C18O.A0g(threadKey2) : null, muteCommunityNotificationDialogFragment.A05, null, null, "community_notif_setting", "messenger", "community_level_mute_all_notif", null, null, AbstractC33030Fii.A00(i2)));
                return;
            case 3:
                C22724AqU c22724AqU = (C22724AqU) AbstractC165617oR.A0o(this.A00);
                ThreadKey threadKey3 = ((ThreadSummary) this.A02).A0i;
                c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, null, null, C18O.A0g(threadKey3), null, "resume_button", AbstractC93724aA.A00(85), "resume_upgraded_group_chat", "messenger", null, null));
                ((C52742Wq) AbstractC165617oR.A0o(this.A01)).A03(C2MT.A03.value, threadKey3.A04);
                return;
            case 4:
                EI1 ei1 = (EI1) this.A02;
                HPA hpa = ei1.A04;
                if (hpa != null) {
                    FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                    Object obj = this.A01;
                    C34677GdV c34677GdV = (C34677GdV) C273418w.A0D(ei1.A0M);
                    Integer numA00 = c34677GdV.A04.A00();
                    if (numA00 == null) {
                        triState = TriState.UNSET;
                    } else if (numA00 == C0RG.A0Y) {
                        triState = TriState.NO;
                    } else if (numA00 == C0RG.A0N || numA00 == C0RG.A0C) {
                        triState = TriState.YES;
                    }
                    int iOrdinal = triState.ordinal();
                    if (iOrdinal == 0) {
                        hashSetA0x = AnonymousClass001.A0x();
                        hashSetA0x.add(obj);
                        enumC32449FKr = EnumC32449FKr.A03;
                    } else {
                        if (iOrdinal != 1) {
                            throw AnonymousClass001.A0P("Attempted to modify audience before audience settings initialized");
                        }
                        hashSetA0x = AnonymousClass001.A0x();
                        hashSetA0x.add(obj);
                        enumC32449FKr = EnumC32449FKr.A04;
                    }
                    C34677GdV.A00(fbUserSession3, hpa, enumC32449FKr, c34677GdV, hashSetA0x);
                    return;
                }
                return;
            case 5:
                ((C34666GdK) this.A00).A06.A00();
                return;
            case 6:
                C27436Cv4 c27436Cv4 = (C27436Cv4) C273318u.A05((Context) this.A00, 82694);
                Ff1 ff1 = (Ff1) this.A02;
                FbUserSession fbUserSession4 = ff1.A00;
                ThreadSummary threadSummary = (ThreadSummary) this.A01;
                ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
                c27436Cv4.A00(fbUserSession4, PauseDuration.A06, threadKeyA0b, null);
                String str = ff1.A04;
                long j2 = threadKeyA0b.A04;
                if (C2TH.A08(threadSummary)) {
                    String str2 = "thread_details";
                    switch (str.hashCode()) {
                        case -855114483:
                            break;
                        case -784302711:
                            if (str.equals("delete_thread_dialog")) {
                                C273418w.A0G(ff1.A03);
                                fbUserSession = ff1.A00;
                                str2 = "channel_delete_dialog";
                                C24750yX.A0G(fbUserSession, 0);
                                C30185ECc.A0A(fbUserSession, Long.valueOf(j2), null, null, null, 174, 2, 106, 50, C30185ECc.A00(str2));
                                break;
                            }
                            break;
                        case -348845384:
                            break;
                        case 1930819188:
                            if (str.equals("thread_menu")) {
                                C273418w.A0G(ff1.A03);
                                fbUserSession = ff1.A00;
                                str2 = "long_press_menu";
                                C24750yX.A0G(fbUserSession, 0);
                                C30185ECc.A0A(fbUserSession, Long.valueOf(j2), null, null, null, 174, 2, 106, 50, C30185ECc.A00(str2));
                                break;
                            }
                            break;
                    }
                }
                if (dialogInterface == null) {
                }
                break;
            case 7:
                Number number = (Number) ((AbstractList) this.A01).get(i);
                if (number == null || number.intValue() != 0) {
                    throw AnonymousClass001.A0P("Option not found");
                }
                C52W c52w = (C52W) C273418w.A0D(((C32784Fbi) this.A02).A03);
                N3P n3p = new N3P();
                n3p.A00((Context) this.A00);
                ECK.A1S(n3p, c52w, FN1.A0j);
                return;
            case 8:
                FbUserSession fbUserSession5 = (FbUserSession) this.A00;
                InboxTrackableItem inboxTrackableItem = (InboxTrackableItem) this.A01;
                if (inboxTrackableItem != null) {
                    AbstractC68873Dk.A00(fbUserSession5).A04(inboxTrackableItem, "dismissmaxfavorite", C05A.A07(AbstractC93754aD.A1b("at", AbstractC33111FkA.A00(C0RG.A00))));
                    return;
                }
                return;
            case 9:
                gbj = (GBJ) this.A02;
                btr = ((C32976FgU) this.A01).A01;
                num = btr == null ? (Integer) btr.A00 : null;
                EnumC183418kA enumC183418kA = (EnumC183418kA) this.A00;
                if (num == null) {
                    G3V g3v = (G3V) C273418w.A0D(gbj.A01);
                    FbUserSession fbUserSession6 = gbj.A00;
                    int iIntValue = num.intValue();
                    if (iIntValue != 0) {
                        if (iIntValue != 1) {
                            if (iIntValue != 2) {
                                throw C18N.A16();
                            }
                            return;
                        }
                        int iOrdinal2 = enumC183418kA.ordinal();
                        if (iOrdinal2 != 0 && iOrdinal2 != 1 && iOrdinal2 != 2) {
                            throw C18N.A16();
                        }
                        GRK grk = (GRK) C273418w.A0D(g3v.A02);
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A01(), "mwb_ef_fwd_limit_banner_ok_clicked");
                        int iA00 = GRK.A00(enumC183418kA);
                        if (c62112rgA0A.isSampled()) {
                            GRK.A02(c62112rgA0A, grk);
                            C62112rg.A07(c62112rgA0A, "violation_type", iA00);
                            c62112rgA0A.Beo();
                            return;
                        }
                        return;
                    }
                    int iOrdinal3 = enumC183418kA.ordinal();
                    if (iOrdinal3 != 0 && iOrdinal3 != 1 && iOrdinal3 != 2) {
                        throw C18N.A16();
                    }
                    GRK grk2 = (GRK) C273418w.A0D(g3v.A02);
                    C62112rg c62112rgA0A2 = C18O.A0A(AbstractC187008qz.A01(), "mwb_ef_fwd_limit_banner_learn_more_clicked");
                    int iA002 = GRK.A00(enumC183418kA);
                    if (c62112rgA0A2.isSampled()) {
                        GRK.A02(c62112rgA0A2, grk2);
                        C62112rg.A07(c62112rgA0A2, "violation_type", iA002);
                        c62112rgA0A2.Beo();
                    }
                    String strA0l = C18O.A0l(C273418w.A09(g3v.A01), C18M.A00(1389), 36883680194659798L);
                    GTB gtb = (GTB) C273418w.A0D(g3v.A03);
                    Context context2 = g3v.A00;
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(strA0l);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    gtb.A0B(context2, uriA04, fbUserSession6);
                    return;
                }
                return;
            default:
                gbj = (GBJ) this.A02;
                btr = ((C32976FgU) this.A01).A00;
                if (btr == null) {
                }
                EnumC183418kA enumC183418kA2 = (EnumC183418kA) this.A00;
                if (num == null) {
                }
                break;
        }
    }
}
