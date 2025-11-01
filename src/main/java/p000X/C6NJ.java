package p000X;

import androidx.media3.common.Timeline;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.6NJ */
/* loaded from: classes4.dex */
public final /* synthetic */ class C6NJ implements Runnable {
    public static final String __redex_internal_original_name = "ExoPlayerImpl2$$ExternalSyntheticLambda18";
    public final /* synthetic */ C132586Ll A00;
    public final /* synthetic */ C6M8 A01;

    public /* synthetic */ C6NJ(C132586Ll c132586Ll, C6M8 c6m8) {
        this.A00 = c132586Ll;
        this.A01 = c6m8;
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x00e2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        C132586Ll c132586Ll = this.A00;
        C6M8 c6m8 = this.A01;
        int i2 = c132586Ll.A03 - c6m8.A01;
        c132586Ll.A03 = i2;
        boolean z = true;
        if (c6m8.A06) {
            c132586Ll.A02 = c6m8.A00;
            c132586Ll.A0J = true;
        }
        int i3 = c132586Ll.A05;
        if (c6m8.A05) {
            i3 = c6m8.A02;
            if (c132586Ll.A0s && i3 == 8) {
                int i4 = c132586Ll.A04 - 1;
                c132586Ll.A04 = i4;
                if (i4 == 0) {
                    c132586Ll.A0K = c6m8.A03.A0F;
                }
            } else {
                i = i3;
                if (i3 == 8) {
                }
                c132586Ll.A05 = i;
            }
            i = i3;
            c132586Ll.A05 = i;
        }
        if (i2 == 0) {
            Timeline timeline = c6m8.A03.A05;
            if (!c132586Ll.A0G.A05.A0D() && timeline.A0D()) {
                c132586Ll.A01 = -1;
                c132586Ll.A07 = 0L;
                c132586Ll.A06 = 0L;
            }
            if (!timeline.A0D()) {
                List listAsList = Arrays.asList(((C6MV) timeline).A07);
                int size = listAsList.size();
                List list = c132586Ll.A0q;
                if (size != list.size()) {
                    AbstractC116205dI.A06(false);
                    throw C0RU.createAndThrow();
                }
                for (int i5 = 0; i5 < listAsList.size(); i5++) {
                    ((C6NE) list.get(i5)).A00 = (Timeline) listAsList.get(i5);
                }
            }
            long j = -9223372036854775807L;
            if (!c132586Ll.A0J || (c6m8.A03.A08.equals(c132586Ll.A0G.A08) && c6m8.A03.A02 == c132586Ll.A0G.A0I)) {
                z = false;
            } else if (!timeline.A0D()) {
                C132716Ly c132716Ly = c6m8.A03;
                C132726Lz c132726Lz = c132716Ly.A08;
                if (c132726Lz.A00()) {
                    j = c6m8.A03.A02;
                } else {
                    long j2 = c132716Ly.A02;
                    Object obj = c132726Lz.A04;
                    C6LS c6ls = c132586Ll.A0g;
                    timeline.A0B(c6ls, obj);
                    j = j2 + c6ls.A02;
                }
            }
            c132586Ll.A0J = false;
            C132586Ll.A0H(c132586Ll, c6m8.A03, i3, c132586Ll.A02, -1, j, z);
        }
    }
}
