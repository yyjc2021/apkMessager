package p000X;

import com.facebook.iorg.common.zero.IorgDialogDisplayContext;
import java.util.EnumMap;

/* loaded from: classes8.dex */
public final class JL7 {
    public EnumMap A00 = new EnumMap(IorgDialogDisplayContext.class);

    public JL7() {
        for (IorgDialogDisplayContext iorgDialogDisplayContext : IorgDialogDisplayContext.values()) {
            this.A00.put((EnumMap) iorgDialogDisplayContext, (IorgDialogDisplayContext) 0);
        }
    }
}
