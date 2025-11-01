package com.facebook.messaging.montage.domain.creation;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.common.model.ResourceCoroutineExtKt;
import com.facebook.messaging.montage.data.creation.repository.MessengerStoryCreationRepositoryImpl;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.service.model.NewMessageResult;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.AbstractC26039CPi;
import p000X.AbstractC33525Fr4;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.BTQ;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C1CO;
import p000X.C1OF;
import p000X.C22571Anq;
import p000X.C23659BGu;
import p000X.C23959BSw;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29008Dky;
import p000X.C33338Fnt;
import p000X.C4V;
import p000X.EnumC94414bQ;
import p000X.G86;
import p000X.G87;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class MessengerStoryCreationUseCase {
    public final C273418w A04 = C273518x.A00(98418);
    public final C273418w A03 = C273518x.A00(98417);
    public final C273418w A02 = C273518x.A00(100399);
    public final C273418w A00 = AbstractC93734aB.A0d();
    public final C273418w A01 = C273518x.A00(16587);

    /* JADX WARN: Removed duplicated region for block: B:80:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(FbUserSession fbUserSession, BTQ btq, MessengerStoryCreationUseCase messengerStoryCreationUseCase, C33338Fnt c33338Fnt, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C29008Dky c29008Dky;
        MontageCard montageCardA04;
        String strA03;
        HT4 ht4;
        if (C29008Dky.A02(18, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(messengerStoryCreationUseCase, interfaceC09350Kg, 18);
            }
        }
        Object objA00 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            MessengerStoryCreationRepositoryImpl messengerStoryCreationRepositoryImpl = (MessengerStoryCreationRepositoryImpl) C273418w.A0D(messengerStoryCreationUseCase.A04);
            Context context = (Context) btq.A00;
            FbUserSession fbUserSession2 = (FbUserSession) btq.A01;
            C22571Anq c22571Anq = new C22571Anq((Message) btq.A02);
            c29008Dky.A01 = messengerStoryCreationUseCase;
            C29008Dky.A00(fbUserSession, btq, c33338Fnt, c29008Dky, 1);
            objA00 = messengerStoryCreationRepositoryImpl.A00(context, fbUserSession2, c22571Anq, c29008Dky);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            btq = (BTQ) c29008Dky.A03;
            messengerStoryCreationUseCase = (MessengerStoryCreationUseCase) c29008Dky.A01;
            C0AX.A01(objA00);
        }
        AbstractC26039CPi abstractC26039CPi = (AbstractC26039CPi) objA00;
        if (abstractC26039CPi instanceof C4V) {
            throw ((C4V) abstractC26039CPi).A01;
        }
        C23959BSw c23959BSw = (C23959BSw) ResourceCoroutineExtKt.A01(abstractC26039CPi);
        if (c23959BSw != null) {
            List list = (List) c23959BSw.A00;
            if (!list.isEmpty()) {
                Message message = (Message) btq.A02;
                ImmutableList immutableList = message.A18;
                C24750yX.A0C(immutableList);
                MediaResource mediaResource = (MediaResource) AbstractC12100Xa.A0V(immutableList);
                if (mediaResource != null) {
                    boolean zAreEqual = C24750yX.areEqual(mediaResource.A0y, "video/mp4");
                    boolean zA1S = AnonymousClass001.A1S(mediaResource.A0L);
                    if (zAreEqual || zA1S) {
                        Uri uri = mediaResource.A0F;
                        if (uri == null || (strA03 = uri.toString()) == null) {
                            strA03 = C24750yX.A03(mediaResource.A0G);
                        }
                        C1OF c1of = (C1OF) C273418w.A0D(messengerStoryCreationUseCase.A01);
                        String str = c23959BSw.A02;
                        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) list);
                        String str2 = c23959BSw.A03;
                        ht4 = (HT4) c23959BSw.A01;
                        if (ht4 != null || (strA0m = ht4.A0m()) == null) {
                            String strA0m = "";
                        }
                        c1of.A0F(message, immutableListCopyOf, str, strA03, str2, strA0m, c23959BSw.A06);
                    } else {
                        strA03 = c23959BSw.A05;
                    }
                    if (strA03 != null) {
                        C1OF c1of2 = (C1OF) C273418w.A0D(messengerStoryCreationUseCase.A01);
                        String str3 = c23959BSw.A02;
                        ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) list);
                        String str22 = c23959BSw.A03;
                        ht4 = (HT4) c23959BSw.A01;
                        if (ht4 != null) {
                            String strA0m2 = "";
                            c1of2.A0F(message, immutableListCopyOf2, str3, strA03, str22, strA0m2, c23959BSw.A06);
                        }
                    }
                }
            }
            C23659BGu c23659BGu = (C23659BGu) c23959BSw.A01;
            if (c23659BGu != null) {
                C273418w.A0G(messengerStoryCreationUseCase.A02);
                FbUserSession fbUserSession3 = (FbUserSession) btq.A01;
                if (C18N.A1X(C1CO.A05(fbUserSession3), 72341693239795184L) && (montageCardA04 = AbstractC33525Fr4.A00.A04(null, null, fbUserSession3, c23659BGu, ((FbUserSessionImpl) fbUserSession3).A00, "", c23959BSw.A04, ((Message) btq.A02).A1q)) != null) {
                    ((G86) C273418w.A0D(((G87) C273418w.A0D(messengerStoryCreationUseCase.A03)).A00)).A00(montageCardA04);
                }
            }
        }
        return new NewMessageResult(EnumC94414bQ.A05, (Message) btq.A02, null, null, C273418w.A00(messengerStoryCreationUseCase.A00));
    }
}
