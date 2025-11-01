package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.view.View;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.store.StickerStoreFragment;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import java.io.Serializable;

/* renamed from: X.NbC */
/* loaded from: classes9.dex */
public final class ViewOnClickListenerC48799NbC implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2826$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    public ViewOnClickListenerC48799NbC(int i, Object obj, Object obj2, boolean z) {
        this.f2826$t = i;
        this.A02 = z;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws PackageManager.NameNotFoundException {
        int iA05;
        String str;
        String str2;
        MI8 mi8;
        int i;
        String str3;
        EnumC46652MKe enumC46652MKe;
        C22367AkT c22367AkTA00;
        switch (this.f2826$t) {
            case 0:
                iA05 = C0DX.A05(27015166);
                Integer num = (Integer) this.A01;
                boolean z = this.A02;
                C24750yX.A0G(num, 0);
                NKb nKb = (NKb) AbstractC272018e.A05(101326);
                Boolean boolValueOf = Boolean.valueOf(z);
                C56332fO c56332fOA01 = C56332fO.A01(C273418w.A03(nKb.A00));
                if (C0JZ.A00(c56332fOA01)) {
                    int iIntValue = num.intValue();
                    if (iIntValue == 1) {
                        str3 = "msgr_thread_header_subtitle_app_link_click";
                    } else if (iIntValue == 2) {
                        str3 = "msgr_thread_info_subtitle_app_link_click";
                    } else if (iIntValue == 0) {
                        str3 = "msgr_thread_info_c50_settings_click";
                    } else {
                        if (iIntValue != 3) {
                            throw C18N.A16();
                        }
                        str3 = "msgr_contextual_imagine_mustache_upsell_click";
                    }
                    int iA03 = AbstractC44813L6s.A03(c56332fOA01, boolValueOf, num, str3);
                    if (iA03 == 1) {
                        enumC46652MKe = EnumC46652MKe.META_AI_CHAT;
                    } else if (iA03 == 2 || iA03 == 0) {
                        enumC46652MKe = EnumC46652MKe.THREAD_INFO;
                    } else {
                        if (iA03 != 3) {
                            throw C18N.A16();
                        }
                        enumC46652MKe = EnumC46652MKe.MUSTACHE_UPSELL;
                    }
                    c56332fOA01.A08(enumC46652MKe, "interaction_source");
                    c56332fOA01.A08(NKb.A00(num), "surface");
                    c56332fOA01.Beo();
                }
                Context context = (Context) this.A00;
                int iIntValue2 = num.intValue();
                if (iIntValue2 != 1) {
                    if (iIntValue2 == 2) {
                        str = "msgr_thread_info_subtitle";
                    } else if (iIntValue2 == 0) {
                        str = "msgr_thread_info";
                    } else {
                        if (iIntValue2 != 3) {
                            throw C18N.A16();
                        }
                        str = "msgr_contextual_imagine_mustache_upsell";
                    }
                    str2 = "thread_info";
                    if (iIntValue2 == 2) {
                        mi8 = MI8.A0G;
                    } else if (iIntValue2 == 0) {
                        mi8 = MI8.A0F;
                    } else {
                        if (iIntValue2 != 3) {
                            throw C18N.A16();
                        }
                        str2 = "mustache_upsell";
                        mi8 = MI8.A0D;
                    }
                } else {
                    str = "msgr_thread_header_subtitle";
                    str2 = "meta_ai_chat";
                    mi8 = MI8.A0E;
                }
                C1BN.A0A();
                C48735NOn.A02(context, mi8, null, "msgr4a", str, str2, "https://www.meta.ai/home", C18N.A08(C1CO.A03(), 72624967807993581L));
                i = 2102690289;
                break;
            case 1:
                iA05 = C0DX.A05(-522987405);
                ((AnonymousClass299) AbstractC29061Hl.A06((AnonymousClass473) this.A00, 67865)).A02(null, (ThreadSummary) this.A01, !this.A02);
                i = 1615996930;
                break;
            case 2:
                iA05 = C0DX.A05(544095414);
                C47849MpK c47849MpK = ((LJK) this.A00).A03;
                if (c47849MpK != null) {
                    StickerPack stickerPack = (StickerPack) this.A01;
                    boolean z2 = this.A02;
                    StickerStoreFragment stickerStoreFragment = c47849MpK.A00;
                    if (stickerStoreFragment.A05 != null) {
                        C34144G8w c34144G8w = stickerStoreFragment.A0R;
                        C2R7 c2r7A0A = AbstractC44813L6s.A0A("sticker_store");
                        c2r7A0A.A0E("action", "sticker_pack_selected");
                        AbstractC44813L6s.A0w(c2r7A0A, c34144G8w, stickerStoreFragment, "sticker_pack", stickerPack.A0B);
                        InterfaceC50571OZg.A00(stickerStoreFragment, new TitleBarButtonSpec[0]);
                        Intent intentA03 = AbstractC76803hP.A03();
                        intentA03.putExtra("stickerPack", stickerPack);
                        intentA03.putExtra(AbstractC56223RyW.A00(10), z2);
                        intentA03.putExtra(AbstractC93724aA.A00(204), (Serializable) stickerStoreFragment.A0F.get());
                        stickerStoreFragment.A05.C5p(intentA03, stickerStoreFragment);
                    }
                }
                i = 1167130803;
                break;
            default:
                iA05 = C0DX.A05(742728319);
                if (!this.A02 && (c22367AkTA00 = AbstractC30195ECn.A00().A00()) != null) {
                    c22367AkTA00.A0E((Context) this.A00, (C0X0) this.A01, null, EnumC28021Bz.A1c.toString(), true);
                }
                i = -1292189981;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
