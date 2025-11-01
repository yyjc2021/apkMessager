package p000X;

import com.google.common.base.MoreObjects;
import java.util.Arrays;

@Deprecated
/* renamed from: X.SlI, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57319SlI {
    public int A00;
    public int A01;
    public int A02;
    public EnumC56739STw A03;

    @Deprecated
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                AbstractC57319SlI abstractC57319SlI = (AbstractC57319SlI) obj;
                if (this.A02 != abstractC57319SlI.A02 || this.A01 != abstractC57319SlI.A01 || this.A00 != abstractC57319SlI.A00 || this.A03 != abstractC57319SlI.A03) {
                }
            }
            return false;
        }
        return true;
    }

    @Deprecated
    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A03, Integer.valueOf(this.A02), Integer.valueOf(this.A01), Integer.valueOf(this.A00)});
    }

    @Deprecated
    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("changeType", this.A03);
        stringHelper.add("mPreviousStateIndex", this.A02);
        stringHelper.add("mNewStateIndex", this.A01);
        stringHelper.add("itemCount", this.A00);
        return stringHelper.toString();
    }
}
