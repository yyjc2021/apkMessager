package p000X;

import org.json.JSONException;

/* renamed from: X.0eV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14990eV implements InterfaceC14870eJ {
    @Override // p000X.InterfaceC14870eJ
    public /* bridge */ /* synthetic */ void Cr1(AbstractC14600ds abstractC14600ds, InterfaceC14920eO interfaceC14920eO) {
        try {
            interfaceC14920eO.A55("healthstats", ((C14790eB) abstractC14600ds).A0B().toString());
        } catch (JSONException e) {
            AbstractC09940Nm.A00("HealthStatsMetricsReporter", "Couldn't log healthstats metrics", e);
        }
    }
}
