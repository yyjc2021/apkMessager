package p000X;

import android.content.Context;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.QOl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53569QOl {
    public Context A00;
    public InterfaceC56076RvQ A01;
    public InterfaceC55716RnH A02;
    public C53917Qif A03;
    public InterfaceC55724RnP A04;
    public C54070Qnh A05;
    public InterfaceC56077RvR A06;
    public InterfaceC55875RrU A07;
    public InterfaceC55726RnR A08;
    public InterfaceC55877RrW A09;
    public InterfaceC55918RsM A0A;
    public InterfaceC55825RqL A0B;
    public QZ6 A0C;
    public InterfaceC55735Rna A0D;
    public ExecutorService A0E;

    public final C52726PsK A00() {
        Context context = this.A00;
        if (context == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        QZ6 qz6 = this.A0C;
        if (qz6 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (this.A07 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (this.A0E == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (this.A0A == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (this.A08 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (this.A0B == null) {
            this.A0B = new RBT();
        }
        if (this.A06 == null) {
            this.A06 = new C54551RAm(context, qz6.A0E.A24());
        }
        if (this.A02 == null) {
            this.A02 = new RAA();
        }
        if (this.A04 == null) {
            this.A04 = new C54548RAj();
        }
        InterfaceC56076RvQ interfaceC56076RvQ = this.A01;
        if (interfaceC56076RvQ != null) {
            C53692QXa c53692QXa = new C53692QXa(qz6);
            InterfaceC55970RtT interfaceC55970RtT = qz6.A0B;
            C53734QZx c53734QZx = qz6.A0A;
            InterfaceC56077RvR interfaceC56077RvR = this.A06;
            if (interfaceC56077RvR == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            HashMap map = new HashMap(2);
            map.put("flow_context", "TranscodeUtilsParams");
            AbstractC93744aC.A1M(UUID.randomUUID(), "waterfall_id", map);
            C53606QRl c53606QRl = new C53606QRl(interfaceC56076RvQ, c53734QZx, map);
            C54561RAw c54561RAw = new C54561RAw();
            c54561RAw.A02 = interfaceC55970RtT;
            c54561RAw.A00 = c53606QRl;
            c54561RAw.A03 = qz6;
            c54561RAw.A01 = interfaceC56077RvR;
            c53692QXa.A09 = c54561RAw;
            c53692QXa.A06 = null;
            this.A0C = new QZ6(c53692QXa);
        }
        InterfaceC55735Rna c54584RBt = this.A0D;
        if (c54584RBt == null) {
            InterfaceC55825RqL interfaceC55825RqL = this.A0B;
            if (interfaceC55825RqL == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c54584RBt = new C54584RBt(new QYO(), interfaceC55825RqL);
            this.A0D = c54584RBt;
        }
        C53917Qif c53917Qif = this.A03;
        if (c53917Qif == null) {
            c53917Qif = new C53917Qif();
            this.A03 = c53917Qif;
        }
        C52726PsK c52726PsK = new C52726PsK();
        QZ6 qz62 = this.A0C;
        if (qz62 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c52726PsK.A0C = qz62;
        Context context2 = this.A00;
        if (context2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c52726PsK.A00 = context2;
        c52726PsK.A05 = this.A05;
        InterfaceC55875RrU interfaceC55875RrU = this.A07;
        if (interfaceC55875RrU == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c52726PsK.A07 = interfaceC55875RrU;
        ExecutorService executorService = this.A0E;
        if (executorService == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c52726PsK.A0E = executorService;
        InterfaceC55918RsM interfaceC55918RsM = this.A0A;
        if (interfaceC55918RsM == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c52726PsK.A0A = interfaceC55918RsM;
        InterfaceC55726RnR interfaceC55726RnR = this.A08;
        if (interfaceC55726RnR == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c52726PsK.A08 = interfaceC55726RnR;
        InterfaceC55877RrW interfaceC55877RrW = this.A09;
        if (interfaceC55877RrW == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c52726PsK.A09 = interfaceC55877RrW;
        InterfaceC55825RqL interfaceC55825RqL2 = this.A0B;
        if (interfaceC55825RqL2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c52726PsK.A0B = interfaceC55825RqL2;
        c52726PsK.A0D = c54584RBt;
        InterfaceC56077RvR interfaceC56077RvR2 = this.A06;
        if (interfaceC56077RvR2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c52726PsK.A06 = interfaceC56077RvR2;
        InterfaceC55716RnH interfaceC55716RnH = this.A02;
        if (interfaceC55716RnH == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c52726PsK.A02 = interfaceC55716RnH;
        InterfaceC55724RnP interfaceC55724RnP = this.A04;
        if (interfaceC55724RnP == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c52726PsK.A04 = interfaceC55724RnP;
        c52726PsK.A01 = this.A01;
        if (c53917Qif == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c52726PsK.A03 = c53917Qif;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52726PsK;
    }
}
