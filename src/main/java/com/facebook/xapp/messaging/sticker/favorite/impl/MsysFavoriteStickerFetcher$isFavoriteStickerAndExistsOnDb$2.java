package com.facebook.xapp.messaging.sticker.favorite.impl;

import com.facebook.msys.mca.MailboxNullable;
import com.facebook.privacy.e2ee.EncryptedBlob;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC42681u7;
import p000X.AnonymousClass001;
import p000X.C0AR;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0RG;
import p000X.C122715q4;
import p000X.C169467w0;
import p000X.C18N;
import p000X.C22550AnU;
import p000X.C24750yX;
import p000X.C29025Dln;
import p000X.C37781kC;
import p000X.C46259LvB;
import p000X.C4BV;
import p000X.C4D0;
import p000X.E91;
import p000X.ECS;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.xapp.messaging.sticker.favorite.impl.MsysFavoriteStickerFetcher$isFavoriteStickerAndExistsOnDb$2", m489f = "MsysFavoriteStickerFetcher.kt", i = {0}, m490l = {103, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1}, m491m = "invokeSuspend", n = {"isStickerFavoritedResult"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class MsysFavoriteStickerFetcher$isFavoriteStickerAndExistsOnDb$2 extends C0NU implements Function2 {
    public final /* synthetic */ E91 $callback;
    public final /* synthetic */ boolean $isEncryptedThread;
    public final /* synthetic */ C46259LvB $mailboxStickerPicker;
    public final /* synthetic */ C37781kC $mailboxTam;
    public final /* synthetic */ String $stickerId;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ C169467w0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsysFavoriteStickerFetcher$isFavoriteStickerAndExistsOnDb$2(C46259LvB c46259LvB, C37781kC c37781kC, E91 e91, C169467w0 c169467w0, String str, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        super(2, interfaceC09350Kg);
        this.$callback = e91;
        this.this$0 = c169467w0;
        this.$isEncryptedThread = z;
        this.$mailboxTam = c37781kC;
        this.$stickerId = str;
        this.$mailboxStickerPicker = c46259LvB;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        E91 e91 = this.$callback;
        C169467w0 c169467w0 = this.this$0;
        boolean z = this.$isEncryptedThread;
        MsysFavoriteStickerFetcher$isFavoriteStickerAndExistsOnDb$2 msysFavoriteStickerFetcher$isFavoriteStickerAndExistsOnDb$2 = new MsysFavoriteStickerFetcher$isFavoriteStickerAndExistsOnDb$2(this.$mailboxStickerPicker, this.$mailboxTam, e91, c169467w0, this.$stickerId, interfaceC09350Kg, z);
        msysFavoriteStickerFetcher$isFavoriteStickerAndExistsOnDb$2.L$0 = obj;
        return msysFavoriteStickerFetcher$isFavoriteStickerAndExistsOnDb$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MsysFavoriteStickerFetcher$isFavoriteStickerAndExistsOnDb$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C4BV c4bvA01;
        E91 e91;
        boolean z;
        ECS ecs;
        ECS ecsA0e;
        boolean z2;
        Object objAAi = obj;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(objAAi);
            C4D0 c4d0 = (C4D0) this.L$0;
            C29025Dln c29025Dln = new C29025Dln(this.$mailboxTam, this.$mailboxStickerPicker, this.$stickerId, null, 2, this.$isEncryptedThread);
            C0AR c0ar = C0AR.A00;
            Integer num = C0RG.A00;
            c4bvA01 = AbstractC42681u7.A01(num, c0ar, c29025Dln, c4d0);
            C122715q4 c122715q4A01 = AbstractC42681u7.A01(num, c0ar, new C22550AnU(this.$mailboxStickerPicker, this.$stickerId, null, 45), c4d0);
            e91 = this.$callback;
            C169467w0 c169467w0 = this.this$0;
            this.L$0 = c4bvA01;
            this.L$1 = e91;
            this.L$2 = c169467w0;
            this.label = 1;
            objAAi = c122715q4A01.AAi(this);
            if (objAAi == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw AnonymousClass001.A0N();
                }
                z = this.Z$0;
                e91 = (E91) this.L$0;
                C0AX.A01(objAAi);
                C24750yX.A0E(objAAi);
                ecsA0e = AbstractC22352AkD.A0e(objAAi);
                z2 = false;
                if (ecsA0e != null && C18N.A04(ecsA0e) > 0) {
                    z2 = true;
                }
                e91.BwT(z, z2);
                return C0Es.A00;
            }
            e91 = (E91) this.L$1;
            c4bvA01 = (C4BV) this.L$0;
            C0AX.A01(objAAi);
        }
        C24750yX.A0E(objAAi);
        MailboxNullable mailboxNullable = (MailboxNullable) objAAi;
        ECS ecs2 = (ECS) mailboxNullable.value;
        z = false;
        if (ecs2 != null && C18N.A04(ecs2) > 0 && (ecs = (ECS) mailboxNullable.value) != null && ecs.mResultSet.getBoolean(0, 0)) {
            z = true;
        }
        C169467w0 c169467w02 = this.this$0;
        this.L$0 = e91;
        this.L$1 = c169467w02;
        this.L$2 = null;
        this.Z$0 = z;
        this.label = 2;
        objAAi = c4bvA01.AAi(this);
        if (objAAi == c0ay) {
            return c0ay;
        }
        C24750yX.A0E(objAAi);
        ecsA0e = AbstractC22352AkD.A0e(objAAi);
        z2 = false;
        if (ecsA0e != null) {
            z2 = true;
        }
        e91.BwT(z, z2);
        return C0Es.A00;
    }
}
