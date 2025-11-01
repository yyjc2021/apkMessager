package p000X;

import android.os.Bundle;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.channelimageediting.model.EmojiGradientModel;
import com.google.common.collect.ImmutableList;

/* renamed from: X.DKw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28077DKw implements InterfaceC30160EAu {
    public final /* synthetic */ C23350B4w A00;

    public C28077DKw(C23350B4w c23350B4w) {
        this.A00 = c23350B4w;
    }

    @Override // p000X.InterfaceC30160EAu
    public void C2h(E6N e6n) {
        C24750yX.A0G(e6n, 0);
        if (e6n instanceof EmojiGradientModel) {
            C23350B4w c23350B4w = this.A00;
            EmojiGradientModel emojiGradientModel = (EmojiGradientModel) e6n;
            c23350B4w.A06 = emojiGradientModel.emoji;
            c23350B4w.A05 = emojiGradientModel.integerGradientColors;
        }
        C23350B4w.A01(this.A00);
    }

    @Override // p000X.InterfaceC30160EAu
    public void C2j(String str) {
        ImmutableList immutableList;
        C24750yX.A0G(str, 0);
        C23350B4w c23350B4w = this.A00;
        c23350B4w.A06 = str;
        if (C27816D5r.A01(c23350B4w.A05)) {
            immutableList = c23350B4w.A05;
        } else {
            C27109Cp0 c27109Cp0 = c23350B4w.A04;
            if (c27109Cp0 == null) {
                C24750yX.A0O("channelImagePresets");
                throw C0RU.createAndThrow();
            }
            immutableList = c27109Cp0.A00.integerGradientColors;
        }
        c23350B4w.A05 = immutableList;
        AbstractC1072652a.A01(c23350B4w.mView);
        C23350B4w.A01(c23350B4w);
    }

    @Override // p000X.InterfaceC30160EAu
    public void C88(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        C23350B4w c23350B4w = this.A00;
        c23350B4w.A05 = immutableList;
        String str = c23350B4w.A06;
        if (str == null) {
            C27109Cp0 c27109Cp0 = c23350B4w.A04;
            if (c27109Cp0 == null) {
                C24750yX.A0O("channelImagePresets");
                throw C0RU.createAndThrow();
            }
            str = c27109Cp0.A00.emoji;
        }
        c23350B4w.A06 = str;
        C23350B4w.A01(c23350B4w);
    }

    @Override // p000X.InterfaceC30160EAu
    public void CP9() {
        C23350B4w c23350B4w = this.A00;
        c23350B4w.A06 = null;
        c23350B4w.A05 = ImmutableList.m410of();
        C23350B4w.A01(c23350B4w);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    @Override // p000X.InterfaceC30160EAu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CRJ() {
        String str;
        EmojiGradientModel emojiGradientModel;
        ImmutableList immutableList;
        EmojiGradientModel emojiGradientModel2;
        C23350B4w c23350B4w = this.A00;
        InterfaceC875145m interfaceC875145m = c23350B4w.A01;
        if (interfaceC875145m == null) {
            C24750yX.A0O("contentViewManager");
        } else {
            if (!interfaceC875145m.Baj()) {
                return;
            }
            int[] iArrA18 = new int[0];
            if (c23350B4w.A06 != null || C27816D5r.A01(c23350B4w.A05)) {
                str = c23350B4w.A06;
                if (str != null) {
                    if (C27816D5r.A01(c23350B4w.A05)) {
                        E6N e6n = c23350B4w.A03;
                        if (e6n != null) {
                            if (!(e6n instanceof EmojiGradientModel) || (emojiGradientModel = (EmojiGradientModel) e6n) == null || (immutableList = emojiGradientModel.integerGradientColors) == null) {
                                iArrA18 = new int[0];
                            }
                        }
                        C24750yX.A0O("defaultChannelImage");
                    } else {
                        immutableList = c23350B4w.A05;
                    }
                    iArrA18 = AbstractC12100Xa.A18(immutableList);
                } else {
                    E6N e6n2 = c23350B4w.A03;
                    if (e6n2 != null) {
                        str = (!(e6n2 instanceof EmojiGradientModel) || (emojiGradientModel2 = (EmojiGradientModel) e6n2) == null) ? null : emojiGradientModel2.emoji;
                        if (C27816D5r.A01(c23350B4w.A05)) {
                        }
                        iArrA18 = AbstractC12100Xa.A18(immutableList);
                    }
                    C24750yX.A0O("defaultChannelImage");
                }
            } else {
                str = null;
            }
            C0X0 c0x0BH4 = c23350B4w.requireActivity().BH4();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("emoji_selection_result_key", str);
            bundleA0G.putIntArray("gradient_selection_result_key", iArrA18);
            c0x0BH4.A1P("emoji_selection_request_key", bundleA0G);
            InterfaceC875145m interfaceC875145m2 = c23350B4w.A01;
            if (interfaceC875145m2 != null) {
                interfaceC875145m2.Coh(C23350B4w.__redex_internal_original_name);
                return;
            }
            C24750yX.A0O("contentViewManager");
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC30160EAu
    public void CUO() {
        C23350B4w c23350B4w = this.A00;
        c23350B4w.A07 = true;
        C23350B4w.A01(c23350B4w);
    }

    @Override // p000X.InterfaceC30160EAu
    public void CZ9(int i) {
        C23350B4w c23350B4w = this.A00;
        c23350B4w.A00 = i;
        LithoView lithoView = c23350B4w.A02;
        if (lithoView == null) {
            AbstractC22352AkD.A12();
            throw C0RU.createAndThrow();
        }
        AbstractC1072652a.A01(lithoView);
        C23350B4w.A01(c23350B4w);
    }
}
