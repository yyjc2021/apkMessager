package p000X;

import com.facebook.presence.note.music.musicpicker.MusicPickerBottomSheetFragment;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DQ8 implements InterfaceC82763se {
    public final /* synthetic */ C479229a A00;
    public final /* synthetic */ C25114Bqh A01;
    public final /* synthetic */ boolean A02;

    @NeverInline
    public DQ8(C479229a c479229a, C25114Bqh c25114Bqh, boolean z) {
        this.A01 = c25114Bqh;
        this.A02 = z;
        this.A00 = c479229a;
    }

    @Override // p000X.InterfaceC82763se
    public String BCG() {
        return AbstractC480029j.A08(this.A00, this.A02 ? 2132028875 : 2132028876);
    }

    @Override // p000X.InterfaceC82763se
    public void CZH(String str) {
        MusicPickerBottomSheetFragment musicPickerBottomSheetFragment = this.A01.A07.A00;
        C27421Cun c27421Cun = MusicPickerBottomSheetFragment.A0K;
        musicPickerBottomSheetFragment.A0C = true;
        if (AbstractC29281Ij.A0B(AbstractC93744aC.A0r(str), AbstractC93744aC.A0r(musicPickerBottomSheetFragment.A08))) {
            return;
        }
        musicPickerBottomSheetFragment.A08 = str;
        MusicPickerBottomSheetFragment.A06(musicPickerBottomSheetFragment, EnumC25902CJa.A03);
        ((C27541Cwy) musicPickerBottomSheetFragment.A0J.getValue()).A00(str);
    }
}
