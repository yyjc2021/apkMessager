package p000X;

import java.io.Serializable;

/* renamed from: X.Tjs, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59190Tjs implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("other_user_fbid", (byte) 11, 1);
    public static final C58942lE A01 = ECK.A0v("thread_fbid", (byte) 11);
    public String other_user_fbid;
    public String thread_fbid;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.other_user_fbid != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.other_user_fbid);
        }
        if (this.thread_fbid != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.thread_fbid);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59190Tjs) {
                    C59190Tjs c59190Tjs = (C59190Tjs) obj;
                    String str = this.other_user_fbid;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c59190Tjs.other_user_fbid;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.thread_fbid;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = c59190Tjs.thread_fbid;
                        if (!GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.other_user_fbid, this.thread_fbid);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
