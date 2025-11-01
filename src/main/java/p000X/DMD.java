package p000X;

import com.facebook.messaging.emoji.composerwithtext.EmojiPickerBottomSheet;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerViewModel$reactToQuicksnap$1;
import com.facebook.p116ui.emoji.model.Emoji;

/* loaded from: classes6.dex */
public final class DMD implements E7X {
    public final /* synthetic */ float A00;
    public final /* synthetic */ float A01;
    public final /* synthetic */ EmojiPickerBottomSheet A02;
    public final /* synthetic */ MsgrQuicksnapViewerFragment A03;
    public final /* synthetic */ C23934BRl A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public DMD(EmojiPickerBottomSheet emojiPickerBottomSheet, MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment, C23934BRl c23934BRl, String str, String str2, float f, float f2) {
        this.A05 = str;
        this.A06 = str2;
        this.A03 = msgrQuicksnapViewerFragment;
        this.A00 = f;
        this.A01 = f2;
        this.A04 = c23934BRl;
        this.A02 = emojiPickerBottomSheet;
    }

    @Override // p000X.E7X
    public void C2l(CL1 cl1, Emoji emoji, String str, boolean z) {
        C24750yX.A0G(emoji, 0);
        String str2 = this.A05;
        String str3 = this.A06;
        MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment = this.A03;
        C27161Cps c27161Cps = msgrQuicksnapViewerFragment.A05;
        if (c27161Cps != null) {
            C27161Cps.A00(c27161Cps, C24750yX.A07(emoji.A00()), this.A00, this.A01);
        }
        C0K4 c0k4 = msgrQuicksnapViewerFragment.A0P;
        C23083Awo c23083Awo = (C23083Awo) c0k4.getValue();
        String strA00 = emoji.A00();
        AbstractC42681u7.A02(null, null, new MsgrQuicksnapViewerViewModel$reactToQuicksnap$1(c23083Awo, str2, str3, strA00, null), AbstractC22353AkE.A15(c23083Awo, strA00, 2), 3);
        C27844D9j c27844D9j = (C27844D9j) C273418w.A0D(msgrQuicksnapViewerFragment.A0K);
        C23934BRl c23934BRl = this.A04;
        c27844D9j.A03(MsgrQuicksnapViewerFragment.A08(c23934BRl));
        ((C23083Awo) c0k4.getValue()).A09 = strA00;
        MsgrQuicksnapViewerFragment.A0A(msgrQuicksnapViewerFragment, c23934BRl);
        this.A02.A0z();
    }
}
