package p000X;

import java.io.Serializable;

/* renamed from: X.1nL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39351nL implements Serializable {
    public static final long serialVersionUID = 1;
    public int _enabled;

    public static C39351nL A00(C49C[] c49cArr) {
        int length = c49cArr.length;
        if (length > 31) {
            throw C18O.A0T("Can not use type `%s` with JacksonFeatureSet: too many entries (%d > 31)", AnonymousClass001.A1a(AnonymousClass001.A0Y(c49cArr[0]), length));
        }
        int iAxv = 0;
        for (C49C c49c : c49cArr) {
            if (c49c.AQm()) {
                iAxv |= c49c.Axv();
            }
        }
        C39351nL c39351nL = new C39351nL();
        c39351nL._enabled = iAxv;
        return c39351nL;
    }
}
