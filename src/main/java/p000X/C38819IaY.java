package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.mention.MentionSuggestionView;
import com.facebook.messaging.photos.editing.TextStylesLayout;
import com.google.common.collect.ImmutableList;

/* renamed from: X.IaY, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38819IaY extends AbstractC35348GqV {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MentionSuggestionView A01;

    public C38819IaY(FbUserSession fbUserSession, MentionSuggestionView mentionSuggestionView) {
        this.A01 = mentionSuggestionView;
        this.A00 = fbUserSession;
    }

    @Override // p000X.HQD
    public void Cq4(G65 g65, ImmutableList immutableList) {
        JYV jyv;
        boolean z;
        TextStylesLayout textStylesLayout;
        IZJ izj;
        IZJ izj2;
        JVU jvu;
        C24750yX.A0G(immutableList, 0);
        MentionSuggestionView mentionSuggestionView = this.A01;
        MentionSuggestionView.A01(this.A00, mentionSuggestionView, immutableList);
        C40618JLm c40618JLm = mentionSuggestionView.A05;
        if (c40618JLm != null) {
            boolean zIsEmpty = immutableList.isEmpty();
            C42041JuR c42041JuR = c40618JLm.A00;
            if (zIsEmpty) {
                MentionSuggestionView mentionSuggestionView2 = c42041JuR.A0d;
                if (mentionSuggestionView2 != null) {
                    C24750yX.A0G(c42041JuR.A0G, 0);
                    if (mentionSuggestionView2.getVisibility() != 8) {
                        C30415EMd c30415EMd = mentionSuggestionView2.A06;
                        if (c30415EMd != null) {
                            c30415EMd.A0E("");
                        }
                        mentionSuggestionView2.setVisibility(8);
                    }
                }
                if (c42041JuR.A0s == EnumC39851Ivw.A0Q && c42041JuR.A0p != null && ((jvu = c42041JuR.A0S) == null || jvu.A00() != C6HZ.A06)) {
                    c42041JuR.A0p.A0G();
                }
                jyv = c42041JuR.A0T;
                if (jyv == null) {
                    return;
                } else {
                    z = false;
                }
            } else {
                MentionSuggestionView mentionSuggestionView3 = c42041JuR.A0d;
                if (mentionSuggestionView3 != null && mentionSuggestionView3.getVisibility() != 0) {
                    mentionSuggestionView3.setVisibility(0);
                }
                if (c42041JuR.A0s == EnumC39851Ivw.A0Q && (textStylesLayout = c42041JuR.A0p) != null) {
                    textStylesLayout.A0F();
                }
                jyv = c42041JuR.A0T;
                if (jyv == null) {
                    return;
                } else {
                    z = true;
                }
            }
            C42349K4c c42349K4c = jyv.A00;
            CallerContext callerContext = C42349K4c.A1j;
            IZU izu = c42349K4c.A18.A06;
            if (z) {
                if (izu == null || (izj2 = izu.A09) == null) {
                    return;
                }
                izj2.A09();
                return;
            }
            if (izu == null || (izj = izu.A09) == null) {
                return;
            }
            izj.A0C();
        }
    }
}
