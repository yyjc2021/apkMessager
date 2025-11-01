package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.base.Preconditions;

/* renamed from: X.6vn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148306vn {
    public FbUserSession A01;
    public InterfaceC164337lz A04;
    public C148316vo A05;
    public C148686wR A06;
    public C148696wS A03 = null;
    public Bundle A00 = null;
    public C148716wU A02 = null;
    public HeterogeneousMap A08 = null;
    public InterfaceC30104E8q A07 = null;
    public String A09 = null;

    public final void A00(FbUserSession fbUserSession) {
        if (fbUserSession != null) {
            this.A01 = fbUserSession;
        } else {
            Preconditions.checkNotNull(fbUserSession);
            throw C0RU.createAndThrow();
        }
    }

    public final void A01(InterfaceC164337lz interfaceC164337lz) {
        if (interfaceC164337lz != null) {
            this.A04 = interfaceC164337lz;
        } else {
            Preconditions.checkNotNull(interfaceC164337lz);
            throw C0RU.createAndThrow();
        }
    }

    public final void A02(C148316vo c148316vo) {
        if (c148316vo != null) {
            this.A05 = c148316vo;
        } else {
            Preconditions.checkNotNull(c148316vo);
            throw C0RU.createAndThrow();
        }
    }
}
