package p000X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.plugins.core.promptsheet.composerentrypoint.MetaAIPromptSheetComposerEntryPointImpl;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ProfileRange;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableMap;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasIcebreakersViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;

/* renamed from: X.AOh, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21479AOh implements InterfaceC44492KxZ {

    /* renamed from: $t */
    public final int f833$t;
    public final Object A00;
    public final String A01;

    public C21479AOh(String str, Object obj, int i) {
        this.f833$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC44492KxZ
    public void onFailure(Throwable th) {
    }

    @Override // p000X.InterfaceC44492KxZ
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Object value;
        switch (this.f833$t) {
            case 0:
                JAI jai = (JAI) obj;
                C24750yX.A0G(jai, 0);
                MetaAIPromptSheetComposerEntryPointImpl metaAIPromptSheetComposerEntryPointImpl = (MetaAIPromptSheetComposerEntryPointImpl) this.A00;
                C273418w.A0G(metaAIPromptSheetComposerEntryPointImpl.A03);
                FbUserSession fbUserSession = metaAIPromptSheetComposerEntryPointImpl.A02;
                if (!C18N.A1X(C1CO.A08(), 36324368078493195L) || jai.A00 != C0RG.A0C) {
                    String str = this.A01;
                    int iAwF = metaAIPromptSheetComposerEntryPointImpl.A0A.AwF();
                    SpannableStringBuilder spannableStringBuilderAppend = AbstractC202609jH.A00(C0RG.A0j, AbstractC10760Rg.A0N(str, '@'), ConstantsKt.CAMERA_ID_FRONT, iAwF).append(' ');
                    if (jai.A00 == C0RG.A0C) {
                        spannableStringBuilderAppend.append((CharSequence) jai.A03).append(' ');
                    }
                    EBB ebb = metaAIPromptSheetComposerEntryPointImpl.A08;
                    C24750yX.A0F(spannableStringBuilderAppend);
                    ebb.CqD(spannableStringBuilderAppend, 0, 0);
                    break;
                } else {
                    Context context = metaAIPromptSheetComposerEntryPointImpl.A00;
                    A6P a6p = (A6P) AbstractC165627oS.A12(context, 69572);
                    String strA00 = C51X.A00(metaAIPromptSheetComposerEntryPointImpl.A07);
                    String strA01 = AbstractC182408iA.A01(context);
                    ThreadKey threadKey = metaAIPromptSheetComposerEntryPointImpl.A09;
                    C17700kr c17700kr = C17700kr.A00;
                    Message messageA0F = a6p.A0F(fbUserSession, null, threadKey, null, ImmutableList.m411of((Object) new ProfileRange(C0RG.A0j, ConstantsKt.CAMERA_ID_FRONT, 0, AbstractC22358AkJ.A06(strA01))), strA00, AbstractC10760Rg.A0b(strA01, jai.A03, ' '), c17700kr, ImmutableList.m410of(), RegularImmutableMap.A03, 0L);
                    EBB ebb2 = metaAIPromptSheetComposerEntryPointImpl.A08;
                    ((C136726b0) ebb2).A00.A1n(C5QV.A0q, messageA0F);
                    break;
                }
                break;
            case 1:
                C40345JAo c40345JAo = (C40345JAo) obj;
                C136646ar c136646ar = ((C137526cQ) this.A00).A00;
                String strA07 = C136646ar.A07(c136646ar);
                String str2 = this.A01;
                int iIndexOf = strA07.indexOf(str2);
                int length = str2.length() + iIndexOf;
                C866241k c866241k = ((OneLineComposerView) c136646ar.A0B).A0Z.A0P;
                if (iIndexOf <= 0) {
                    iIndexOf = 0;
                }
                c866241k.A06(c40345JAo.A04, iIndexOf, length);
                break;
            case 2:
                Fragment fragment = (Fragment) this.A00;
                String str3 = this.A01;
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment);
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                AbstractC42681u7.A02(null, AbstractC42631u1.A00, new C43311Kcy(fragment, str3, null, 7), lifecycleScope, 2);
                break;
            case 3:
                CanvasIcebreakersViewModel canvasIcebreakersViewModel = (CanvasIcebreakersViewModel) ((C39624IsE) this.A00).A01.getValue();
                String str4 = this.A01;
                C24750yX.A0G(str4, 0);
                canvasIcebreakersViewModel.A04 = EnumC39783Iuq.A02;
                AbstractC42681u7.A02(null, AbstractC42501to.A00, new C43311Kcy(canvasIcebreakersViewModel, str4, null, 4), ViewModelKt.getViewModelScope(canvasIcebreakersViewModel), 2);
                break;
            case 4:
                InspirationViewModel inspirationViewModel = (InspirationViewModel) ((C39625IsF) this.A00).A01.getValue();
                String str5 = this.A01;
                C24750yX.A0G(str5, 0);
                inspirationViewModel.A05 = EnumC39783Iuq.A02;
                C0WC c0wc = inspirationViewModel.A0C;
                do {
                    value = c0wc.getValue();
                } while (!C41759Jn4.A01((C41759Jn4) value, value, c0wc, true));
                AbstractC42681u7.A02(null, AbstractC42501to.A00, new C43311Kcy(inspirationViewModel, str5, null, 6), ViewModelKt.getViewModelScope(inspirationViewModel), 2);
                break;
            default:
                Fragment fragment2 = (Fragment) this.A00;
                String str6 = this.A01;
                LifecycleCoroutineScope lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(fragment2);
                AbstractC63382tr abstractC63382tr2 = AbstractC42501to.A00;
                AbstractC42681u7.A02(null, AbstractC42631u1.A00, new C43311Kcy(fragment2, str6, null, 8), lifecycleScope2, 2);
                break;
        }
    }
}
