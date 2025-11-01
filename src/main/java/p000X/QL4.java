package p000X;

import android.os.Handler;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class QL4 {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public long A0D;
    public AnonymousClass493 A0E;
    public final Handler A0F = AnonymousClass001.A09();

    public QL4() {
        this.A06 = -1L;
        this.A08 = -1L;
        this.A07 = -1L;
        this.A04 = -1L;
        this.A05 = -1L;
        this.A01 = -1L;
        this.A02 = -1L;
        this.A0C = -1L;
        this.A0D = -1L;
        this.A0A = -1L;
        this.A0B = -1L;
        this.A03 = -1L;
        this.A09 = -1L;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36323053818761023L)) {
            this.A06 = 0L;
        }
        if (mobileConfigUnsafeContext.Ac4(36323053818826560L)) {
            this.A08 = 0L;
        }
        if (mobileConfigUnsafeContext.Ac4(36323053818892097L)) {
            this.A07 = 0L;
        }
        if (mobileConfigUnsafeContext.Ac4(36323053818957634L)) {
            this.A04 = 0L;
        }
        if (mobileConfigUnsafeContext.Ac4(36323053819023171L)) {
            this.A05 = 0L;
        }
        if (mobileConfigUnsafeContext.Ac4(36323053819088708L)) {
            this.A01 = 0L;
        }
        if (mobileConfigUnsafeContext.Ac4(36323053819154245L)) {
            this.A02 = 0L;
        }
        if (mobileConfigUnsafeContext.Ac4(36323053819219782L)) {
            this.A0C = 0L;
        }
        if (mobileConfigUnsafeContext.Ac4(36323053819285319L)) {
            this.A0D = 0L;
        }
        if (mobileConfigUnsafeContext.Ac4(36323053819350856L)) {
            this.A0A = 0L;
        }
        if (mobileConfigUnsafeContext.Ac4(36323053819416393L)) {
            this.A0B = 0L;
        }
        if (mobileConfigUnsafeContext.Ac4(36323053819481930L)) {
            this.A03 = 0L;
        }
        if (mobileConfigUnsafeContext.Ac4(36323053819547467L)) {
            this.A09 = 0L;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (this.A06 != -1 || this.A08 != -1 || this.A07 != -1) {
            arrayListA0t.add("RenderCore.RenderTreeMounted");
        }
        if (this.A04 != -1 || this.A05 != -1 || this.A01 != -1 || this.A02 != -1) {
            arrayListA0t.add("RenderCore.MountItem.Mount");
        }
        if (this.A0C != -1 || this.A0D != -1) {
            arrayListA0t.add(C18M.A00(64));
        }
        if (this.A0A != -1 || this.A0B != -1) {
            arrayListA0t.add(C18M.A00(138));
        }
        if (this.A03 != -1) {
            arrayListA0t.add("RenderCore.IncrementalMount.End");
        }
        if (this.A09 != -1) {
            arrayListA0t.add("Litho.StateUpdateEnqueued");
        }
        if (arrayListA0t.size() > 0) {
            this.A0E = new P48(this, (String[]) arrayListA0t.toArray(new String[0]));
        }
    }
}
