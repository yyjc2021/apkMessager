package p000X;

import com.facebook.messaging.montage.composer.mention.MentionSuggestionView;

/* loaded from: classes8.dex */
public final class KH5 implements InterfaceC44536KyI {
    public final /* synthetic */ MentionSuggestionView A00;

    public KH5(MentionSuggestionView mentionSuggestionView) {
        this.A00 = mentionSuggestionView;
    }

    @Override // p000X.InterfaceC44536KyI
    public void CV8() {
        MentionSuggestionView mentionSuggestionView = this.A00;
        InterfaceC44603KzN interfaceC44603KzN = MentionSuggestionView.A0B;
        C40618JLm c40618JLm = mentionSuggestionView.A05;
        if (c40618JLm != null) {
            C42041JuR c42041JuR = c40618JLm.A00;
            if (c42041JuR.A0s == EnumC39851Ivw.A0K) {
                c42041JuR.A0h();
            }
        }
    }

    @Override // p000X.InterfaceC44536KyI
    public void CV9(int i) {
        MentionSuggestionView mentionSuggestionView = this.A00;
        InterfaceC44603KzN interfaceC44603KzN = MentionSuggestionView.A0B;
        if (i != mentionSuggestionView.A00) {
            CVA(i);
        }
    }

    @Override // p000X.InterfaceC44536KyI
    public void CVA(int i) {
        MentionSuggestionView mentionSuggestionView = this.A00;
        InterfaceC44603KzN interfaceC44603KzN = MentionSuggestionView.A0B;
        mentionSuggestionView.A00 = i;
        mentionSuggestionView.setPadding(mentionSuggestionView.getPaddingLeft(), mentionSuggestionView.getPaddingTop(), mentionSuggestionView.getPaddingRight(), i);
    }
}
