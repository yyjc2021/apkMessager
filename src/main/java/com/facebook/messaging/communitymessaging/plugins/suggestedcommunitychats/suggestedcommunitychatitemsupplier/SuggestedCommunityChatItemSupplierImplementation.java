package com.facebook.messaging.communitymessaging.plugins.suggestedcommunitychats.suggestedcommunitychatitemsupplier;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.quicklog.MarkerEditor;
import com.google.common.collect.ImmutableList;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.AbstractC29061Hl;
import p000X.BTO;
import p000X.C0RU;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C1C4;
import p000X.C22724AqU;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2RD;
import p000X.C30591Op;
import p000X.C31737Erc;
import p000X.C31743Eri;
import p000X.C34993Gil;
import p000X.C34Q;
import p000X.C35611gH;
import p000X.C35641gK;
import p000X.C35701gQ;
import p000X.C673433o;
import p000X.C673633q;
import p000X.ECE;
import p000X.ECr;
import p000X.EnumC28011By;
import p000X.EnumC28201Db;
import p000X.EnumC35341fo;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class SuggestedCommunityChatItemSupplierImplementation {
    public C34Q A00;
    public C31743Eri A01;
    public boolean A02;
    public boolean A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C35611gH A0G;
    public final C35641gK A0H;
    public final MailboxCallback A0I;
    public final C34993Gil A0J;
    public final boolean A0K;
    public final Context A0L;

    public SuggestedCommunityChatItemSupplierImplementation(Context context, FbUserSession fbUserSession, C35611gH c35611gH, C35641gK c35641gK) {
        C24750yX.A0J(c35611gH, context);
        this.A0H = c35641gK;
        this.A0G = c35611gH;
        this.A0L = context;
        this.A04 = fbUserSession;
        this.A0A = C273518x.A00(163937);
        this.A0B = C273518x.A00(163938);
        this.A0E = C273518x.A00(68618);
        this.A06 = C273518x.A00(67225);
        this.A07 = C273518x.A00(67226);
        this.A05 = C273318u.A00(83048);
        this.A0F = C273318u.A00(99830);
        this.A0C = C273518x.A00(16414);
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 65699);
        this.A0D = C273518x.A00(68574);
        this.A09 = C273518x.A00(67227);
        this.A0K = C18O.A1W(c35641gK.A00(), EnumC28011By.A0M);
        this.A0J = new C34993Gil(this, 1);
        this.A0I = new ECr(this, 24);
    }

    public final ImmutableList A00() {
        C31743Eri c31743Eri;
        List list;
        List list2;
        List list3;
        List list4;
        List list5;
        ImmutableList.Builder builder = ImmutableList.builder();
        if (this.A03 && (c31743Eri = this.A01) != null && (list = c31743Eri.A00) != null && (!list.isEmpty())) {
            C30591Op c30591Op = (C30591Op) C273418w.A0D(this.A07);
            FbUserSession fbUserSession = this.A04;
            MarkerEditor markerEditorWithMarker = C273418w.A0C(c30591Op.A01).withMarker(283652050);
            markerEditorWithMarker.annotate("INBOX_FOLDER_ENABLED", ((C35701gQ) C273418w.A0D(c30591Op.A00)).A02(fbUserSession));
            EnumC28201Db enumC28201Db = EnumC28201Db.A07;
            markerEditorWithMarker.annotate("INBOX_FILTER_TYPE", enumC28201Db.toString());
            markerEditorWithMarker.annotate("SUGGESTED_CHANNELS_ENABLED", true);
            markerEditorWithMarker.annotate("SUGGESTED_CHANNELS_RENDERED", true);
            markerEditorWithMarker.markerEditingCompleted();
            Context context = this.A0L;
            BTO bto = new BTO(EnumC35341fo.A0A, C18N.A0t(context, 2132033656), C18N.A0t(context, 2132033655));
            C673433o c673433o = new C673433o(null, C673433o.A01);
            c673433o.A00 = bto;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) c673433o);
            if (this.A02) {
                C22724AqU c22724AqU = (C22724AqU) C273418w.A0D(this.A05);
                C31743Eri c31743Eri2 = this.A01;
                c22724AqU.A02(new CommunityMessagingLoggerModel(null, null, null, null, null, null, null, "channels_folder", "channels_folder_rendered", "chats_inbox", null, C18O.A0x("suggested_channels_count", String.valueOf((c31743Eri2 == null || (list5 = c31743Eri2.A00) == null) ? null : Integer.valueOf(list5.size())))));
            }
            C31743Eri c31743Eri3 = this.A01;
            if (c31743Eri3 == null || (list2 = c31743Eri3.A00) == null) {
                list2 = C17700kr.A00;
            }
            int size = list2.size();
            C31743Eri c31743Eri4 = this.A01;
            if (c31743Eri4 != null && (list4 = c31743Eri4.A00) != null) {
                int i = 0;
                for (Object obj : list4) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    C31737Erc c31737Erc = (C31737Erc) obj;
                    C24750yX.A0G(c31737Erc, 1);
                    C673633q c673633q = new C673633q(null, C673633q.A03);
                    c673633q.A02 = c31737Erc;
                    c673633q.A00 = i;
                    c673633q.A01 = size;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) c673633q);
                    if (this.A02) {
                        ((C22724AqU) C273418w.A0D(this.A05)).A02(new CommunityMessagingLoggerModel(null, null, String.valueOf(c31737Erc.A03), String.valueOf(c31737Erc.A02), String.valueOf(c31737Erc.A05), null, ECE.A00(208), "channels_folder", "channel_row_loaded", "chats_inbox", null, null));
                    }
                    i = i2;
                }
            }
            if (this.A02 && this.A0K) {
                C2RD c2rd = (C2RD) C273418w.A0D(this.A06);
                C31743Eri c31743Eri5 = this.A01;
                C2RD.A05(fbUserSession, c2rd, enumC28201Db, C18O.A0x("suggested_channels_count", String.valueOf((c31743Eri5 == null || (list3 = c31743Eri5.A00) == null) ? 0 : list3.size())), 4);
            }
            this.A02 = false;
        }
        return C1C4.A01(builder);
    }
}
