package p000X;

import com.facebook.messaging.montage.model.art.ArtItem;
import com.google.common.collect.ImmutableList;

/* renamed from: X.JDx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40428JDx {
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean A00(ArtItem artItem) {
        C40763JRi c40763JRi;
        FZN fzn;
        if (artItem == null || (c40763JRi = artItem.A02) == null) {
            return false;
        }
        ImmutableList immutableList = c40763JRi.A01;
        return C0DB.A00(immutableList) && immutableList != null && (fzn = (FZN) immutableList.get(0)) != null && fzn.A03;
    }
}
