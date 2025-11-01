package com.facebook.messaging.sharedalbum.repository;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharedalbum.model.Photos;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import java.util.List;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC42831uN;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C123075qq;
import p000X.C183888l0;
import p000X.C22684Apk;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27358CtM;
import p000X.C29712Dx5;
import p000X.C48313Mz7;
import p000X.C5VO;
import p000X.InterfaceC09350Kg;
import p000X.QNI;

@DebugMetadata(m488c = "com.facebook.messaging.sharedalbum.repository.SharedAlbumAddToAlbumRepository$addToAlbumWithExistingAttachmentE2EE$1$1", m489f = "SharedAlbumAddToAlbumRepository.kt", i = {}, m490l = {79, 101}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: com.facebook.messaging.sharedalbum.repository.SharedAlbumAddToAlbumRepository$addToAlbumWithExistingAttachmentE2EE$1$1 */
/* loaded from: classes6.dex */
public final class C0176x8b4f0aeb extends C0NU implements Function2 {
    public final /* synthetic */ long $albumId;
    public final /* synthetic */ long $entryPoint;
    public final /* synthetic */ Parcelable $mediaItems;
    public final /* synthetic */ long $serverThreadKey;
    public int label;
    public final /* synthetic */ C27358CtM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0176x8b4f0aeb(Parcelable parcelable, C27358CtM c27358CtM, InterfaceC09350Kg interfaceC09350Kg, long j, long j2, long j3) {
        super(2, interfaceC09350Kg);
        this.$mediaItems = parcelable;
        this.this$0 = c27358CtM;
        this.$serverThreadKey = j;
        this.$albumId = j2;
        this.$entryPoint = j3;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new C0176x8b4f0aeb(this.$mediaItems, this.this$0, interfaceC09350Kg, this.$serverThreadKey, this.$albumId, this.$entryPoint);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C0176x8b4f0aeb) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c1  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objA0D;
        Object objA0D2;
        Object objA0D3;
        InterfaceC09350Kg interfaceC09350Kg;
        int i;
        Parcelable parcelable;
        Object objA00 = obj;
        C0AY c0ay = C0AY.A02;
        int i2 = this.label;
        if (i2 == 0) {
            C0AX.A01(objA00);
            Parcelable parcelable2 = this.$mediaItems;
            if (!(parcelable2 instanceof Photos)) {
                boolean z = parcelable2 instanceof VideoAttachment;
                if (z) {
                    C27358CtM c27358CtM = this.this$0;
                    C29712Dx5 c29712Dx5 = new C29712Dx5(c27358CtM, this.$serverThreadKey, this.$albumId, this.$entryPoint);
                    if (!z) {
                        C123075qq c123075qq = (C123075qq) C273418w.A0D(c27358CtM.A06);
                        C183888l0 c183888l0 = (C183888l0) C273418w.A0D(c27358CtM.A05);
                        RepositoryHelperKt.A06(c27358CtM.A00, (C48313Mz7) C273418w.A0D(c27358CtM.A07), c183888l0, (QNI) c27358CtM.A08.getValue(), c123075qq, (VideoAttachment) parcelable2, c29712Dx5);
                    } else if (parcelable2 instanceof SharedMedia) {
                        FbUserSession fbUserSession = c27358CtM.A00;
                        MediaResource mediaResource = ((SharedMedia) parcelable2).A03;
                        C24750yX.A0C(mediaResource);
                        C123075qq c123075qq2 = (C123075qq) C273418w.A0D(c27358CtM.A06);
                        RepositoryHelperKt.A05(fbUserSession, (C48313Mz7) C273418w.A0D(c27358CtM.A07), (C183888l0) C273418w.A0D(c27358CtM.A05), mediaResource, (QNI) c27358CtM.A08.getValue(), c123075qq2, c29712Dx5);
                    }
                } else if (parcelable2 instanceof SharedMedia) {
                    SharedMedia sharedMedia = (SharedMedia) parcelable2;
                    if (sharedMedia.A03.A0R != C5VO.A0I) {
                        objA0D = C273418w.A0D(this.this$0.A02);
                        objA0D2 = C273418w.A0D(this.this$0.A06);
                        objA0D3 = C273418w.A0D(this.this$0.A05);
                        this.label = 2;
                        interfaceC09350Kg = null;
                        i = 31;
                        parcelable = sharedMedia;
                    }
                    C27358CtM c27358CtM2 = this.this$0;
                    C29712Dx5 c29712Dx52 = new C29712Dx5(c27358CtM2, this.$serverThreadKey, this.$albumId, this.$entryPoint);
                    if (!z) {
                    }
                }
                return C0Es.A00;
            }
            parcelable = parcelable2;
            objA0D = C273418w.A0D(this.this$0.A02);
            objA0D2 = C273418w.A0D(this.this$0.A06);
            objA0D3 = C273418w.A0D(this.this$0.A05);
            this.label = 1;
            interfaceC09350Kg = null;
            i = 30;
            objA00 = AbstractC42831uN.A00(this, new C22684Apk(objA0D2, objA0D, objA0D3, parcelable, interfaceC09350Kg, i));
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        C27358CtM.A00(this.this$0, (List) objA00, this.$serverThreadKey, this.$albumId, this.$entryPoint);
        return C0Es.A00;
    }
}
