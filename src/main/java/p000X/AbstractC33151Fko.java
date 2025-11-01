package p000X;

import com.facebook.messaging.model.messagemetadata.MessageMetadataAtTextRange;
import com.facebook.messaging.model.messagemetadata.common.MessageMetadata;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Fko, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33151Fko {
    public static final ImmutableList A00(ImmutableList immutableList) {
        ImmutableList immutableListBuild;
        if (immutableList == null) {
            immutableListBuild = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                MessageMetadataAtTextRange messageMetadataAtTextRange = (MessageMetadataAtTextRange) c4ggA0e.next();
                AbstractC93754aD.A1J(messageMetadataAtTextRange);
                if (messageMetadataAtTextRange.A02 == FLN.A03) {
                    MessageMetadata messageMetadata = messageMetadataAtTextRange.A03;
                    if ((messageMetadata != null ? messageMetadata.BLO() : null) == EnumC56745SUd.A05) {
                        C24750yX.A0K(messageMetadata, "null cannot be cast to non-null type com.facebook.messaging.model.messagemetadata.types.p2ppayments.P2PPaymentMetadata");
                        builder.add((Object) messageMetadata);
                    }
                }
            }
            immutableListBuild = builder.build();
        }
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }
}
