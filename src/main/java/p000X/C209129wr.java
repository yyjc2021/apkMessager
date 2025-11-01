package p000X;

import com.facebook.messaging.sharedimage.SharedMedia;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.9wr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209129wr {
    public int A00;
    public ImmutableList A01;
    public String A02;
    public String A03;
    public boolean A04;
    public boolean A05;

    public C209129wr(C209129wr c209129wr, ImmutableList immutableList) {
        this.A03 = c209129wr.A03;
        this.A02 = c209129wr.A02;
        this.A05 = c209129wr.A05;
        this.A04 = c209129wr.A04;
        this.A00 = c209129wr.A00;
        this.A01 = immutableList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public C209129wr A00(C5VO c5vo) {
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = this.A01.iterator();
        while (it.hasNext()) {
            SharedMedia sharedMedia = (SharedMedia) it.next();
            if (sharedMedia.A03.A0R != c5vo) {
                builder.add((Object) sharedMedia);
            }
        }
        return new C209129wr(this, builder.build());
    }
}
