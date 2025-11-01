package p000X;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import redex.C$StoreFenceHelper;

/* renamed from: X.P7j */
/* loaded from: classes10.dex */
public final class C51868P7j extends C38441lR {
    public static final int A00;
    public static final long serialVersionUID = 1;
    public int _formatGeneratorFeatures;
    public int _formatParserFeatures;

    static {
        if (0 < EnumC52260PjF.values().length) {
            throw AnonymousClass001.A0R("enabledByDefault");
        }
        int i = 0;
        for (PjG pjG : PjG.values()) {
            if (pjG._defaultState) {
                i |= pjG._mask;
            }
        }
        A00 = i;
    }

    public C51868P7j() {
        super(null);
        this._formatParserFeatures = 0;
        this._formatGeneratorFeatures = A00;
    }

    private final C51871P7m A01(C39321nI c39321nI, OutputStream outputStream, int i, int i2) {
        C51871P7m c51871P7m = new C51871P7m(this._objectCodec, c39321nI, null, i);
        c51871P7m.A03 = 0;
        c51871P7m.A0C = C51871P7m.A0F;
        c51871P7m.A00 = -2;
        c51871P7m.A05 = new C51870P7l(EnumC38481lV.STRICT_DUPLICATE_DETECTION.A00(i) ? new C111185Jg(c51871P7m) : null, null, null, 0);
        c51871P7m.A01 = i2;
        c51871P7m.A09 = PjG.WRITE_MINIMAL_INTS.AQn(i2);
        c51871P7m.A08 = PjG.WRITE_MINIMAL_DOUBLES.AQn(i2);
        c51871P7m.A04 = c39321nI.A0B;
        c51871P7m.A06 = outputStream;
        PjG pjG = PjG.STRINGREF;
        c51871P7m.A07 = pjG.AQn(i2) ? AnonymousClass001.A0w() : null;
        C39321nI.A00(c39321nI.A03);
        byte[] bArrA02 = c39321nI.A0D.A02(1, 16000);
        c39321nI.A03 = bArrA02;
        c51871P7m.A0A = bArrA02;
        int length = bArrA02.length;
        c51871P7m.A02 = length;
        c51871P7m.A0B = c39321nI.A06();
        if (length < 770) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0C(length, 770, "Internal encoding buffer length (", ") too short, must be at least "));
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (PjG.WRITE_TYPE_HEADER.AQn(i2)) {
            C51871P7m.A0M(c51871P7m, 192, 55799);
        }
        if (pjG.AQn(i2)) {
            C51871P7m.A0M(c51871P7m, 192, 256);
        }
        return c51871P7m;
    }

    @Override // p000X.C38441lR
    /* renamed from: A02 */
    public C58D A0D(C39321nI c39321nI, InputStream inputStream) throws IOException {
        byte[] bArr = c39321nI.A02;
        if (bArr != null) {
            C39321nI.A00(bArr);
            throw C0RU.createAndThrow();
        }
        byte[] bArrA02 = c39321nI.A0D.A02(0, 0);
        c39321nI.A02 = bArrA02;
        int i = 0;
        int i2 = this._factoryFeatures;
        int i3 = this._parserFeatures;
        AbstractC91914Qt abstractC91914Qt = this._objectCodec;
        C38521lZ c38521lZA04 = this.A01.A04(i2);
        if (inputStream != null) {
            int i4 = 0;
            do {
                int i5 = inputStream.read(bArrA02, i, bArrA02.length - i);
                if (i5 < 1) {
                    break;
                }
                i += i5;
                i4 += i5;
            } while (i4 < 1);
        }
        return new C58D(abstractC91914Qt, c39321nI, c38521lZA04, inputStream, bArrA02, i3, i, true);
    }

    @Override // p000X.C38441lR
    public /* bridge */ /* synthetic */ C4MK A09(C39321nI c39321nI, OutputStream outputStream) {
        return A01(c39321nI, outputStream, this._generatorFeatures, this._formatGeneratorFeatures);
    }

    @Override // p000X.C38441lR
    public /* bridge */ /* synthetic */ C4MK A0A(C39321nI c39321nI, Writer writer) {
        throw AnonymousClass001.A0q("Can not create generator for non-byte-based target");
    }

    @Override // p000X.C38441lR
    public /* bridge */ /* synthetic */ C4MK A0B(OutputStream outputStream) {
        return A01(A07(A06(outputStream), false), outputStream, this._generatorFeatures, this._formatGeneratorFeatures);
    }

    @Override // p000X.C38441lR
    public /* bridge */ /* synthetic */ C4MK A0C(OutputStream outputStream, Integer num) {
        return A01(A07(A06(outputStream), false), outputStream, this._generatorFeatures, this._formatGeneratorFeatures);
    }

    @Override // p000X.C38441lR
    public AbstractC78133k5 A0E(C39321nI c39321nI, Reader reader) {
        throw AnonymousClass001.A0q("Can not create parser for non-byte-based source");
    }

    @Override // p000X.C38441lR
    public /* bridge */ /* synthetic */ AbstractC78133k5 A0F(C39321nI c39321nI, byte[] bArr, int i) {
        int i2 = this._factoryFeatures;
        return new C58D(this._objectCodec, c39321nI, this.A01.A04(i2), null, bArr, this._parserFeatures, i, false);
    }

    @Override // p000X.C38441lR
    public AbstractC78133k5 A0G(C39321nI c39321nI, char[] cArr, int i) {
        throw AnonymousClass001.A0q("Can not create parser for non-byte-based source");
    }

    @Override // p000X.C38441lR
    public /* bridge */ /* synthetic */ AbstractC78133k5 A0H(File file) {
        return A0D(A07(A06(file), true), new FileInputStream(file));
    }

    @Override // p000X.C38441lR
    public /* bridge */ /* synthetic */ AbstractC78133k5 A0I(InputStream inputStream) {
        return A0D(A07(A06(inputStream), false), inputStream);
    }

    @Override // p000X.C38441lR
    public /* bridge */ /* synthetic */ AbstractC78133k5 A0J(byte[] bArr) {
        int length = bArr.length;
        return new C58D(this._objectCodec, A07(new C39281nE(this._errorReportConfiguration, bArr, 0, length, !A0K()), true), this.A01.A04(this._factoryFeatures), null, bArr, this._parserFeatures, length, false);
    }

    @Override // p000X.C38441lR
    public boolean A0K() {
        return true;
    }

    @Override // p000X.C38441lR
    public boolean A0L() {
        return false;
    }

    @Override // p000X.C38441lR
    public Object readResolve() {
        C51868P7j c51868P7j = new C51868P7j(this, this._objectCodec);
        c51868P7j._formatParserFeatures = this._formatParserFeatures;
        c51868P7j._formatGeneratorFeatures = this._formatGeneratorFeatures;
        return c51868P7j;
    }
}
