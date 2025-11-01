package p000X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import com.facebook.xapp.messaging.commmunitymessaging.role.participantmetadata.CommunityRoleParticipantMetadata;

/* renamed from: X.6ho */
/* loaded from: classes4.dex */
public final class C140536ho extends C140526hn {
    public final Context A00;
    public final Integer A01;

    public C140536ho(Context context) {
        super(null, null, true);
        this.A00 = context;
        this.A01 = C0RG.A07;
    }

    @Override // p000X.C140526hn, p000X.InterfaceC22233AiB
    public CharSequence BEd(InterfaceC21908AcS interfaceC21908AcS) {
        EnumC182658ij enumC182658ij;
        int i;
        C24750yX.A0G(interfaceC21908AcS, 0);
        CharSequence charSequenceBEd = super.BEd(interfaceC21908AcS);
        CommunityRoleParticipantMetadata communityRoleParticipantMetadata = (CommunityRoleParticipantMetadata) ((AbstractC187088rA) ((C131016Ek) interfaceC21908AcS).A00).A05.A02().A00(CommunityRoleParticipantMetadata.A01);
        if (communityRoleParticipantMetadata != null && (enumC182658ij = communityRoleParticipantMetadata.A00) != null) {
            switch (enumC182658ij.ordinal()) {
                case 0:
                    i = 2132018112;
                    break;
                case 1:
                case 2:
                case 4:
                case 6:
                    break;
                case 3:
                    i = 2132026961;
                    break;
                case 5:
                    i = 2132020006;
                    break;
                case 7:
                    i = 2132025221;
                    break;
                case 8:
                    i = 2132025269;
                    break;
                default:
                    throw C18N.A16();
            }
            String string = this.A00.getString(i);
            if (string != null && !AbstractC18130li.A0Q(string)) {
                SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append(charSequenceBEd).append((CharSequence) " \u00b7 ").append((CharSequence) string);
                C24750yX.A0F(spannableStringBuilderAppend);
                return spannableStringBuilderAppend;
            }
        }
        return charSequenceBEd;
    }
}
