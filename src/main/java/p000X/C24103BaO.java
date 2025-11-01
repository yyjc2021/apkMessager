package p000X;

import com.facebook.messaging.aibot.page.customcommand.AiPageCustomCommand;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.BaO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24103BaO extends C1H4 {
    public MigColorScheme A00;
    public List A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        DBB dbbA00 = AbstractC22361AkM.A0T(c479229a, 0).A00(c479229a.A06, this.A00);
        for (AiPageCustomCommand aiPageCustomCommand : this.A01) {
            C27858DAo c27858DAoA00 = C27858DAo.A00();
            c27858DAoA00.A09(aiPageCustomCommand.A04);
            c27858DAoA00.A08(aiPageCustomCommand.A03);
            C27858DAo.A01(dbbA00, c27858DAoA00);
        }
        return dbbA00.A0A();
    }
}
