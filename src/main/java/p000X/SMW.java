package p000X;

import android.graphics.Region;

/* loaded from: classes11.dex */
public final class SMW extends C46450M1y {
    @Override // android.view.SurfaceView, android.view.View
    public boolean gatherTransparentRegion(Region region) {
        if (region != null) {
            int[] iArrA1Z = AbstractC36435HSq.A1Z();
            getLocationInWindow(iArrA1Z);
            int z = getZ() > 0.0f ? (int) getZ() : 0;
            int i = iArrA1Z[0];
            region.op(i - z, iArrA1Z[1] - z, i + (getRight() - getLeft()) + z, iArrA1Z[1] + (getBottom() - getTop()) + (z * 3), Region.Op.DIFFERENCE);
        }
        return true;
    }
}
