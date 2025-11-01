package com.facebook.messaging.sharedalbum.repository;

import com.facebook.messaging.sharedalbum.model.Photos;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC16250gj;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0RU;
import p000X.C123075qq;
import p000X.C183888l0;
import p000X.C24750yX;
import p000X.C41739Jmk;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.sharedalbum.repository.RepositoryHelperKt$getAttachmentListFromPhotos$2$attachments$1", m489f = "RepositoryHelper.kt", i = {0, 0}, m490l = {159}, m491m = "invokeSuspend", n = {"destination$iv$iv", "index$iv$iv$iv"}, s = {"L$3", "I$0"})
/* loaded from: classes6.dex */
public final class RepositoryHelperKt$getAttachmentListFromPhotos$2$attachments$1 extends C0NU implements Function2 {
    public final /* synthetic */ C41739Jmk $imageFetcher;
    public final /* synthetic */ C183888l0 $mediaResourceUtil;
    public final /* synthetic */ Photos $photoList;
    public final /* synthetic */ C123075qq $tamAttachmentUtil;
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RepositoryHelperKt$getAttachmentListFromPhotos$2$attachments$1(Photos photos, C183888l0 c183888l0, C123075qq c123075qq, C41739Jmk c41739Jmk, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.$photoList = photos;
        this.$imageFetcher = c41739Jmk;
        this.$tamAttachmentUtil = c123075qq;
        this.$mediaResourceUtil = c183888l0;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Photos photos = this.$photoList;
        C41739Jmk c41739Jmk = this.$imageFetcher;
        return new RepositoryHelperKt$getAttachmentListFromPhotos$2$attachments$1(photos, this.$mediaResourceUtil, this.$tamAttachmentUtil, c41739Jmk, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((RepositoryHelperKt$getAttachmentListFromPhotos$2$attachments$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0055 -> B:6:0x0022). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C41739Jmk c41739Jmk;
        C123075qq c123075qq;
        C183888l0 c183888l0;
        Collection collectionA0t;
        Iterator it;
        int i;
        C0AY c0ay = C0AY.A02;
        int i2 = this.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            ImmutableList immutableList = this.$photoList.A00;
            c41739Jmk = this.$imageFetcher;
            c123075qq = this.$tamAttachmentUtil;
            c183888l0 = this.$mediaResourceUtil;
            collectionA0t = AnonymousClass001.A0t();
            it = immutableList.iterator();
            i = 0;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            int i3 = this.I$0;
            it = (Iterator) this.L$4;
            collectionA0t = (Collection) this.L$3;
            c183888l0 = (C183888l0) this.L$2;
            c123075qq = (C123075qq) this.L$1;
            c41739Jmk = (C41739Jmk) this.L$0;
            C0AX.A01(obj);
            if (obj != null) {
                collectionA0t.add(obj);
            }
            i = i3;
            if (it.hasNext()) {
                Object next = it.next();
                i3 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                Photo photo = (Photo) next;
                C24750yX.A0F(photo);
                this.L$0 = c41739Jmk;
                this.L$1 = c123075qq;
                this.L$2 = c183888l0;
                this.L$3 = collectionA0t;
                this.L$4 = it;
                this.I$0 = i3;
                this.label = 1;
                obj = RepositoryHelperKt.A02(c183888l0, c123075qq, c41739Jmk, photo, this, i);
                if (obj == c0ay) {
                    return c0ay;
                }
                if (obj != null) {
                }
                i = i3;
                if (it.hasNext()) {
                    return collectionA0t;
                }
            }
        }
    }
}
