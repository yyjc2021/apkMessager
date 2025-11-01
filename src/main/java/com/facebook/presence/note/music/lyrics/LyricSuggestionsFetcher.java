package com.facebook.presence.note.music.lyrics;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC29061Hl;
import p000X.AbstractC62092re;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C18P;
import p000X.C22388Ako;
import p000X.C23000AvB;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28276DSw;
import p000X.C59113TiQ;
import p000X.C5L7;
import p000X.ECr;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes6.dex */
public final class LyricSuggestionsFetcher {
    public FbUserSession A00;

    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(InterfaceC09350Kg interfaceC09350Kg, long j) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(15, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 15);
            }
        }
        Object objA00 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C273418w c273418wA02 = AbstractC29061Hl.A02(this.A00, 65710);
            SettableFuture settableFutureA0f = C18N.A0f();
            MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c273418wA02);
            C22388Ako c22388AkoA00 = C22388Ako.A00(settableFutureA0f, MapboxConstants.ANIMATION_DURATION_SHORT);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22388AkoA00);
            AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA06, interfaceExecutorC879147rARm, new C59113TiQ(11, j, mailboxFeatureA0Z, mailboxFutureImplA06, mailboxFutureImplA04), false);
            c23000AvB.A00 = 1;
            objA00 = C5L7.A00(settableFutureA0f, c23000AvB);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        C24750yX.A0E(objA00);
        return objA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(InterfaceC09350Kg interfaceC09350Kg, long j) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(16, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 16);
            }
        }
        Object objA00 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C273418w c273418wA02 = AbstractC29061Hl.A02(this.A00, 65710);
            SettableFuture settableFutureA0f = C18N.A0f();
            MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c273418wA02);
            ECr eCr = new ECr(settableFutureA0f, 114);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, eCr);
            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C28276DSw(26, j, mailboxFeatureA0Z, mailboxFutureImplA06), false);
            c23000AvB.A00 = 1;
            objA00 = C5L7.A00(settableFutureA0f, c23000AvB);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        C24750yX.A0E(objA00);
        return objA00;
    }
}
