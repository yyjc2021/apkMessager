package p000X;

import com.facebook.user.model.User;
import java.util.Arrays;

@Deprecated
/* renamed from: X.Iky */
/* loaded from: classes8.dex */
public abstract class AbstractC39269Iky extends AbstractC39270Ikz {
    public User A00;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC39269Iky) {
            return this.A00.A0n.equals(((AbstractC39269Iky) obj).A00.A0n);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00.A0n});
    }
}
