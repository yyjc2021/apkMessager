package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.meta.metaai.psi.model.MetaAIPsiConversationModel;

/* renamed from: X.IsK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39630IsK extends AbstractC37436Hqc {
    public static final String __redex_internal_original_name = "MetaAIPsiThreadMessagesFragment";

    public static final MetaAIPsiConversationModel A01(C39630IsK c39630IsK) {
        Parcelable.Creator creator;
        Bundle bundleRequireArguments = c39630IsK.requireArguments();
        Object obj = MetaAIPsiConversationModel.class.getDeclaredField("CREATOR").get(null);
        if (!(obj instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) obj) == null) {
            throw AbstractC22361AkM.A0i(MetaAIPsiConversationModel.class);
        }
        MetaAIPsiConversationModel metaAIPsiConversationModel = (MetaAIPsiConversationModel) AbstractC22358AkJ.A0I(bundleRequireArguments, creator, MetaAIPsiConversationModel.class, "CONVERSATION_MODEL_KEY");
        if (metaAIPsiConversationModel != null) {
            return metaAIPsiConversationModel;
        }
        throw AnonymousClass001.A0O();
    }
}
