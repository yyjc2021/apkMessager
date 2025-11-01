package com.facebook.presence.note.music.musicpicker;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C18960nH;
import p000X.C27185CqG;
import p000X.C273418w;
import p000X.C27421Cun;
import p000X.C27455CvO;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.presence.note.music.musicpicker.MusicPickerBottomSheetFragment$fetchMusicFromGQL$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0207x375b0aed extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ C273418w $montageQPLLogger$delegate$inlined;
    public final /* synthetic */ MusicPickerBottomSheetFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0207x375b0aed(C27r c27r, MusicPickerBottomSheetFragment musicPickerBottomSheetFragment, C273418w c273418w) {
        super(c27r);
        this.this$0 = musicPickerBottomSheetFragment;
        this.$montageQPLLogger$delegate$inlined = c273418w;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        C273418w c273418w = this.$montageQPLLogger$delegate$inlined;
        C27421Cun c27421Cun = MusicPickerBottomSheetFragment.A0K;
        ((C27455CvO) C273418w.A0D(c273418w)).A00();
        C273418w.A0C(((C27185CqG) C273418w.A0D(this.this$0.A0E)).A01).markerEnd(913384463, (short) 3);
        C18960nH.A0H("MusicPickerBottomSheetFragment", "Failed to fetch music list", th);
    }
}
