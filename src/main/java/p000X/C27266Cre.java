package p000X;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: X.Cre */
/* loaded from: classes6.dex */
public final class C27266Cre {
    public LAD A00;
    public C273418w A01;
    public InterfaceC12030Wt A02;
    public InterfaceC12090Wz A03;

    public static final Object A00(C4AO c4ao, long j) {
        try {
            return c4ao.get(j, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            C18960nH.A0I("AvatarDetailMsys", "Error on Avatar Detail Msys", e);
            return null;
        }
    }
}
