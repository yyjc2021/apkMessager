package com.facebook.messaging.montage.data.creation.repository;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.common.model.ResourceCoroutineExtKt;
import com.facebook.messaging.montage.data.creation.datasource.MessengerStoryCreationDataSourceImpl;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22360AkL;
import p000X.AbstractC26039CPi;
import p000X.AbstractC38141kx;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.AnonymousClass177;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C22571Anq;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29008Dky;
import p000X.C29965E3g;
import p000X.C37991kY;
import p000X.C58472je;
import p000X.C5VO;
import p000X.ECF;
import p000X.ECG;
import p000X.ECI;
import p000X.EZD;
import p000X.EZE;
import p000X.EZF;
import p000X.EZG;
import p000X.EZH;
import p000X.GRM;
import p000X.InterfaceC09350Kg;

/* loaded from: classes7.dex */
public final class MessengerStoryCreationRepositoryImpl {
    public final C273418w A00 = C273518x.A00(81939);
    public final C273418w A03 = C273518x.A00(100980);
    public final C273418w A02 = C273518x.A00(100979);
    public final C273418w A01 = C273518x.A00(100978);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00d3  */
    /* JADX WARN: Type inference failed for: r7v5, types: [X.2je, com.facebook.graphql.calls.GraphQlCallInput] */
    /* JADX WARN: Type inference failed for: r8v1, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A00(Context context, FbUserSession fbUserSession, C22571Anq c22571Anq, InterfaceC09350Kg interfaceC09350Kg) {
        C29008Dky c29008Dky;
        ?? A1R;
        MessengerStoryCreationRepositoryImpl messengerStoryCreationRepositoryImpl;
        String str;
        EZG ezg;
        GraphQlCallInput eze;
        String str2;
        MessengerStoryCreationRepositoryImpl messengerStoryCreationRepositoryImpl2;
        Context context2 = context;
        FbUserSession fbUserSession2 = fbUserSession;
        C22571Anq c22571Anq2 = c22571Anq;
        if (C29008Dky.A02(17, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(this, interfaceC09350Kg, 17);
            }
        }
        Object objA00 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            AbstractC22360AkL.A1B(this.A01, fbUserSession2);
            C24750yX.A0G(c22571Anq2, 1);
            Message message = (Message) c22571Anq2.A00;
            String strA1A = AbstractC165607oQ.A1A(message.A1C, "music_usage_metadata");
            AbstractC38141kx abstractC38141kxA0F = null;
            if (strA1A != null) {
                try {
                    abstractC38141kxA0F = C37991kY.A00().A0F(strA1A);
                } catch (Exception unused) {
                }
                if (abstractC38141kxA0F != null) {
                    AbstractC38141kx<AbstractC38141kx> abstractC38141kxA0G = abstractC38141kxA0F.A0G("music_songs_used");
                    C24750yX.A0K(abstractC38141kxA0G, AbstractC93724aA.A00(189));
                    A1R = AnonymousClass177.A1R(abstractC38141kxA0G);
                    for (AbstractC38141kx abstractC38141kx : abstractC38141kxA0G) {
                        C58472je c58472jeA0H = AbstractC22352AkD.A0H(49);
                        String strA11 = ECG.A11(abstractC38141kx, "music_song_id");
                        C24750yX.A0C(strA11);
                        c58472jeA0H.A0A("music_song_id", strA11);
                        c58472jeA0H.A09("music_song_start_time_in_ms", ECI.A0r(abstractC38141kx, "music_song_start_time_in_ms"));
                        c58472jeA0H.A09("derived_content_start_time_in_ms", ECI.A0r(abstractC38141kx, "derived_content_start_time_in_ms"));
                        c58472jeA0H.A09("overlap_duration_in_ms", ECI.A0r(abstractC38141kx, "overlap_duration_in_ms"));
                        A1R.add(c58472jeA0H);
                    }
                } else {
                    A1R = C17700kr.A00;
                }
                C58472je c58472je = null;
                c58472je = null;
                if (!A1R.isEmpty() && (str = message.A1a) != null) {
                    ?? A0H = AbstractC22352AkD.A0H(48);
                    A0H.A0B("music_songs_used", A1R);
                    A0H.A0A("derived_content_id", str);
                    c58472je = A0H;
                }
                if (c58472je != null) {
                    MessengerStoryCreationDataSourceImpl messengerStoryCreationDataSourceImpl = (MessengerStoryCreationDataSourceImpl) C273418w.A0D(this.A00);
                    String str3 = ((Message) c22571Anq2.A00).A1f;
                    if (str3 == null) {
                        str3 = "";
                    }
                    c29008Dky.A01 = this;
                    c29008Dky.A02 = context2;
                    c29008Dky.A03 = fbUserSession2;
                    c29008Dky.A04 = c22571Anq2;
                    c29008Dky.A00 = 1;
                    if (messengerStoryCreationDataSourceImpl.A01(context2, fbUserSession2, c58472je, str3, c29008Dky) == c0ay) {
                        return c0ay;
                    }
                }
                messengerStoryCreationRepositoryImpl = this;
            }
            return ResourceCoroutineExtKt.A00((AbstractC26039CPi) objA00, new C29965E3g(messengerStoryCreationRepositoryImpl2, 47));
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            ?? r8 = c29008Dky.A01;
            C0AX.A01(objA00);
            messengerStoryCreationRepositoryImpl2 = r8;
            return ResourceCoroutineExtKt.A00((AbstractC26039CPi) objA00, new C29965E3g(messengerStoryCreationRepositoryImpl2, 47));
        }
        c22571Anq2 = (C22571Anq) c29008Dky.A04;
        fbUserSession2 = (FbUserSession) c29008Dky.A03;
        context2 = (Context) c29008Dky.A02;
        MessengerStoryCreationRepositoryImpl messengerStoryCreationRepositoryImpl3 = (MessengerStoryCreationRepositoryImpl) c29008Dky.A01;
        C0AX.A01(objA00);
        messengerStoryCreationRepositoryImpl = messengerStoryCreationRepositoryImpl3;
        GRM grm = (GRM) C273418w.A0D(messengerStoryCreationRepositoryImpl.A02);
        boolean zA1X = AbstractC165627oS.A1X(1, fbUserSession2, c22571Anq2);
        EZF ezf = new EZF();
        C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(103);
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        String str4 = ((FbUserSessionImpl) fbUserSession2).A00;
        AbstractC22354AkF.A1B(AbstractC93734aB.A0Q(anonymousClass067, str4, "target_id"), c58472jeA0H2, "self");
        ezf.A06(c58472jeA0H2, "stories");
        Message message2 = (Message) c22571Anq2.A00;
        EZH ezh = new EZH();
        ezh.A0A("actor_id", str4);
        ezh.A0B("audiences", C24750yX.A07(ezf));
        ezh.A07("audiences_is_complete", true);
        ezh.A0A(AbstractC22351AkC.A00(134), C18O.A0e());
        ezh.A0A(Property.SYMBOL_Z_ORDER_SOURCE, "MESSENGER");
        ImmutableMap immutableMap = message2.A1B;
        ezh.A0A(AbstractC50862Ofx.A00(4), AbstractC165607oQ.A1A(immutableMap, "entry_point"));
        Object objA0i = immutableMap.get("composition_session_id");
        if (objA0i == null) {
            objA0i = C18P.A0i();
        }
        AbstractC22354AkF.A1B(AbstractC93734aB.A0Q(anonymousClass067, objA0i, AbstractC93724aA.A00(7)), ezh, "logging");
        MediaResource mediaResource = (MediaResource) ECF.A1C(message2.A18);
        if (mediaResource == null) {
            ezg = null;
        } else {
            ezg = new EZG();
            if (mediaResource.A0R != C5VO.A0I && mediaResource.A0L == null && mediaResource.A0N == null) {
                eze = new EZD();
                eze.A0A("offline_threading_id", message2.A1q);
                eze.A0B("overlays", GRM.A02(message2, grm));
                eze.A06(GRM.A00(message2), "media_attributions");
                eze.A0A("id", message2.A1a);
                str2 = "photo";
            } else {
                eze = new EZE();
                eze.A0A("offline_threading_id", message2.A1q);
                eze.A0B("overlays", GRM.A02(message2, grm));
                eze.A0A("id", message2.A1a);
                eze.A06(GRM.A00(message2), "media_attributions");
                str2 = "video";
            }
            ezg.A06(eze, str2);
        }
        ezh.A0B("attachments", C24750yX.A07(ezg));
        String strA1A2 = AbstractC165607oQ.A1A(immutableMap, "composition_session_id");
        if (strA1A2 == null) {
            strA1A2 = C18P.A0i();
        }
        ezh.A0A("idempotence_token", strA1A2);
        boolean z = Boolean.parseBoolean(AbstractC165607oQ.A1A(message2.A1C, "should_trigger_xpost_to_ig"));
        C273418w.A0G(grm.A00);
        if (C18N.A1X(C1CO.A05(fbUserSession2), 72341783434043075L) && z) {
            C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, Boolean.valueOf(zA1X), "should_check_setting_is_on");
            C06T.A00(c06tA0Q, true, "should_trigger_xpost_to_ig");
            AbstractC22354AkF.A1B(c06tA0Q, ezh, "fb_to_ig_xpost_metadata");
        }
        MessengerStoryCreationDataSourceImpl messengerStoryCreationDataSourceImpl2 = (MessengerStoryCreationDataSourceImpl) C273418w.A0D(messengerStoryCreationRepositoryImpl.A00);
        String str5 = ((Message) c22571Anq2.A00).A1f;
        if (str5 == null) {
            str5 = "";
        }
        c29008Dky.A01 = messengerStoryCreationRepositoryImpl;
        c29008Dky.A02 = null;
        c29008Dky.A03 = null;
        c29008Dky.A04 = null;
        c29008Dky.A00 = 2;
        objA00 = messengerStoryCreationDataSourceImpl2.A00(context2, ezh, fbUserSession2, str5, c29008Dky);
        messengerStoryCreationRepositoryImpl2 = messengerStoryCreationRepositoryImpl;
        if (objA00 == c0ay) {
            return c0ay;
        }
        return ResourceCoroutineExtKt.A00((AbstractC26039CPi) objA00, new C29965E3g(messengerStoryCreationRepositoryImpl2, 47));
    }
}
