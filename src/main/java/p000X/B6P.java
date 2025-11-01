package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B6P extends AbstractC26071CQo {
    public static final B6P A00 = new B6P();

    public B6P() {
        this.A00 = "pose_template_name";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof B6P);
    }

    public int hashCode() {
        return -1042201859;
    }

    public String toString() {
        return "PoseTemplate";
    }
}
