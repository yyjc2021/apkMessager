package com.facebook.photos.local;

import android.database.Cursor;
import com.facebook.ipc.media.MediaItem;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0PY;
import p000X.C0V6;
import p000X.C273418w;
import p000X.C54034Qmf;
import p000X.C54074Qnm;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.photos.local.MediaCursorUtil$getMediaItems$1", m489f = "MediaCursorUtil.kt", i = {0}, m490l = {265}, m491m = "invokeSuspend", n = {"$this$sequence"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class MediaCursorUtil$getMediaItems$1 extends C0V6 implements Function2 {
    public final /* synthetic */ boolean $supportsSphericalData;
    public final /* synthetic */ boolean $supportsVideoMetadata;
    public final /* synthetic */ Cursor $this_getMediaItems;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C54034Qmf this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaCursorUtil$getMediaItems$1(Cursor cursor, C54034Qmf c54034Qmf, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) {
        super(2, interfaceC09350Kg);
        this.$this_getMediaItems = cursor;
        this.this$0 = c54034Qmf;
        this.$supportsSphericalData = z;
        this.$supportsVideoMetadata = z2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        MediaCursorUtil$getMediaItems$1 mediaCursorUtil$getMediaItems$1 = new MediaCursorUtil$getMediaItems$1(this.$this_getMediaItems, this.this$0, interfaceC09350Kg, this.$supportsSphericalData, this.$supportsVideoMetadata);
        mediaCursorUtil$getMediaItems$1.L$0 = obj;
        return mediaCursorUtil$getMediaItems$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MediaCursorUtil$getMediaItems$1) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0PY c0py;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            c0py = (C0PY) this.L$0;
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            c0py = (C0PY) this.L$0;
            C0AX.A01(obj);
        }
        while (this.$this_getMediaItems.moveToNext()) {
            MediaItem mediaItemA09 = ((C54074Qnm) C273418w.A0D(this.this$0.A00)).A09(this.$this_getMediaItems, this.$supportsSphericalData, this.$supportsVideoMetadata);
            this.L$0 = c0py;
            this.label = 1;
            if (c0py.A00(mediaItemA09, this) == c0ay) {
                return c0ay;
            }
        }
        return C0Es.A00;
    }
}
