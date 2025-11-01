package p000X;

import com.facebook.messaging.montage.composer.mention.MentionSuggestionView;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.photos.editing.TextStylesLayout;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.messaging.photos.editing.layer.TextLayer;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.google.common.base.Preconditions;

/* renamed from: X.JXo */
/* loaded from: classes8.dex */
public final class C40911JXo {
    public int A00;
    public final /* synthetic */ C42041JuR A01;

    public C40911JXo(C42041JuR c42041JuR) {
        this.A01 = c42041JuR;
    }

    public void A00(String str) {
        C30415EMd c30415EMd;
        C30415EMd c30415EMd2;
        C42041JuR c42041JuR = this.A01;
        if (str == null) {
            MentionSuggestionView mentionSuggestionView = c42041JuR.A0d;
            if (mentionSuggestionView == null || (c30415EMd2 = mentionSuggestionView.A06) == null) {
                return;
            }
            c30415EMd2.A0E("");
            return;
        }
        C42041JuR.A0C(c42041JuR);
        MentionSuggestionView mentionSuggestionView2 = c42041JuR.A0d;
        if (mentionSuggestionView2 == null || (c30415EMd = mentionSuggestionView2.A06) == null) {
            return;
        }
        if (str.length() == 0) {
            str = "*";
        }
        c30415EMd.A0E(str);
    }

    public void A01(boolean z) {
        String str;
        C42041JuR c42041JuR = this.A01;
        EnumC39851Ivw enumC39851Ivw = c42041JuR.A0s;
        if (z) {
            if (enumC39851Ivw != EnumC39851Ivw.A0G) {
                C42041JuR.A0H(c42041JuR, EnumC39851Ivw.A0Q);
                return;
            }
            return;
        }
        if (enumC39851Ivw == EnumC39851Ivw.A0Q || enumC39851Ivw == EnumC39851Ivw.A0G) {
            C42041JuR.A0H(c42041JuR, EnumC39851Ivw.A0I);
        }
        TextLayer textLayer = c42041JuR.A0r;
        if (textLayer != null) {
            int length = textLayer.A0A.length();
            int iA00 = textLayer.A04;
            TextStylesLayout textStylesLayout = c42041JuR.A0p;
            if (textStylesLayout != null) {
                iA00 = JEE.A00(C0RG.A00(28)[textStylesLayout.A05.A00]);
            }
            Integer num = textLayer.A0B;
            if (num != null) {
                switch (num.intValue()) {
                    case 1:
                        str = "SOLID_RECTANGLE";
                        break;
                    case 2:
                        str = "OPACITY_RECTANGLE";
                        break;
                    case 3:
                        str = "BUBBLE";
                        break;
                    default:
                        str = "NON";
                        break;
                }
            } else {
                str = LigerHttpResponseHandler.DEFAULT_REASON;
            }
            String str2 = c42041JuR.A0o.A0T(textLayer) ? EnumC39884IwT.MENTION.name : null;
            Integer num2 = C0RG.A0u;
            Integer num3 = C0RG.A0N;
            String strA00 = JEL.A00(C0RG.A0C);
            Preconditions.checkArgument(AnonymousClass001.A1N(iA00));
            Preconditions.checkArgument(C18O.A1S(length));
            ((Layer) c42041JuR.A0r).A07 = new CompositionInfo(num2, num3, strA00, null, str2, null, null, null, null, str, -1, 0, 0, 0, 0, 0, -1, -1, -1, iA00, length);
        }
        EnumC39851Ivw enumC39851Ivw2 = c42041JuR.A0s;
        if (enumC39851Ivw2 == EnumC39851Ivw.A0M || enumC39851Ivw2 == EnumC39851Ivw.A0K || enumC39851Ivw2 == EnumC39851Ivw.A02 || enumC39851Ivw2 == EnumC39851Ivw.A0L) {
            return;
        }
        c42041JuR.A0a.requestFocus();
    }
}
