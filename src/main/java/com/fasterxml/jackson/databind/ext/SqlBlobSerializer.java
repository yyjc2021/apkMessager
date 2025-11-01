package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.ser.std.StdScalarSerializer;
import java.sql.Blob;
import java.sql.SQLException;
import p000X.AbstractC111145Jc;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C4N8;
import p000X.C4UL;
import p000X.C79333mP;
import p000X.EnumC39391nP;

@JacksonStdImpl
/* loaded from: classes3.dex */
public class SqlBlobSerializer extends StdScalarSerializer {
    public SqlBlobSerializer() {
        super(Blob.class);
    }

    public static void A00(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Blob blob) throws SQLException, C79333mP {
        try {
            c4mk.A0v(abstractC90784Lo._config._base._defaultBase64, blob.getBinaryStream(), -1);
        } catch (SQLException e) {
            throw new C79333mP(((C4N8) abstractC90784Lo).A00, "Failed to access `java.sql.Blob` value to write as binary value", e);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) throws SQLException, C79333mP {
        Blob blob = (Blob) obj;
        C4UL c4ulA01 = abstractC111145Jc.A01(c4mk, abstractC111145Jc.A03(EnumC39391nP.A07, blob));
        A00(c4mk, abstractC90784Lo, blob);
        abstractC111145Jc.A02(c4mk, c4ulA01);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws SQLException, C79333mP {
        A00(c4mk, abstractC90784Lo, (Blob) obj);
    }
}
