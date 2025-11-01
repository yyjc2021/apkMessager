package p000X;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.fasterxml.jackson.datatype.guava.ser.CacheSerializer;
import com.fasterxml.jackson.datatype.guava.ser.MultimapSerializer;
import com.fasterxml.jackson.datatype.guava.ser.RangeSerializer;
import com.fasterxml.jackson.datatype.guava.ser.RangeSetSerializer;
import com.fasterxml.jackson.datatype.guava.ser.TableSerializer;
import com.google.common.collect.Range;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class RDI implements InterfaceC39141my {
    @Override // p000X.InterfaceC39141my
    public JsonSerializer AU5(AnonymousClass373 anonymousClass373) {
        return null;
    }

    @Override // p000X.InterfaceC39141my
    public JsonSerializer AUD(C63872uv c63872uv) {
        return null;
    }

    @Override // p000X.InterfaceC39141my
    public JsonSerializer AUE(C83823us c83823us) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC39141my
    public JsonSerializer AUS(JsonSerializer jsonSerializer, JsonSerializer jsonSerializer2, C38791m0 c38791m0, C38421lP c38421lP, AbstractC111145Jc abstractC111145Jc, C63862uu c63862uu) {
        Set set;
        int i;
        CacheSerializer cacheSerializer;
        if (!(this instanceof C1n5)) {
            return null;
        }
        if (C4G6.class.isAssignableFrom(c63862uu._class)) {
            AbstractC72713Vx abstractC72713VxA02 = c38791m0.A02();
            C38381lL c38381lL = c38421lP.A07;
            Object objA0f = abstractC72713VxA02.A0f(c38381lL);
            C83743ui c83743uiA0A = c38791m0.A0A(c38381lL, C4G6.class);
            set = c83743uiA0A != null ? c83743uiA0A._ignored : null;
            i = 0;
            MultimapSerializer multimapSerializer = new MultimapSerializer(c63862uu._class, false);
            multimapSerializer._type = c63862uu;
            multimapSerializer._property = null;
            multimapSerializer._keySerializer = jsonSerializer;
            multimapSerializer._valueTypeSerializer = abstractC111145Jc;
            multimapSerializer._valueSerializer = jsonSerializer2;
            multimapSerializer._ignoredEntries = set;
            multimapSerializer._filterId = objA0f;
            multimapSerializer._sortKeys = false;
            multimapSerializer._dynamicValueSerializers = C51889PKs.A00;
            cacheSerializer = multimapSerializer;
        } else {
            if (!InterfaceC50553OYf.class.isAssignableFrom(c63862uu._class)) {
                return null;
            }
            AbstractC72713Vx abstractC72713VxA022 = c38791m0.A02();
            C38381lL c38381lL2 = c38421lP.A07;
            Object objA0f2 = abstractC72713VxA022.A0f(c38381lL2);
            C83743ui c83743uiA0A2 = c38791m0.A0A(c38381lL2, InterfaceC50553OYf.class);
            set = c83743uiA0A2 != null ? c83743uiA0A2._ignored : null;
            i = 0;
            CacheSerializer cacheSerializer2 = new CacheSerializer(c63862uu._class, false);
            cacheSerializer2._type = c63862uu;
            cacheSerializer2._property = null;
            cacheSerializer2._keySerializer = jsonSerializer;
            cacheSerializer2._valueTypeSerializer = abstractC111145Jc;
            cacheSerializer2._valueSerializer = jsonSerializer2;
            cacheSerializer2._ignoredEntries = set;
            cacheSerializer2._filterId = objA0f2;
            cacheSerializer2._sortKeys = false;
            cacheSerializer2._dynamicValueSerializers = C51889PKs.A00;
            cacheSerializer = cacheSerializer2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = i;
        return cacheSerializer;
    }

    @Override // p000X.InterfaceC39141my
    public JsonSerializer AUT(C83603uR c83603uR) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC39141my
    public JsonSerializer AUZ(AbstractC38111ku abstractC38111ku) {
        TableSerializer tableSerializer;
        if (!(this instanceof C1n5)) {
            return null;
        }
        Class cls = abstractC38111ku._class;
        if (AbstractC83793uo.class.isAssignableFrom(cls)) {
            return new RangeSetSerializer();
        }
        if (Range.class.isAssignableFrom(cls)) {
            AbstractC38111ku abstractC38111kuA00 = C1n5.A00(abstractC38111ku, Range.class);
            C54712RJs c54712RJs = C53833Qgy.A00;
            EnumC38811m2 enumC38811m2 = EnumC38811m2.ANY;
            RangeSerializer rangeSerializer = new RangeSerializer(abstractC38111kuA00);
            rangeSerializer._rangeType = abstractC38111kuA00;
            rangeSerializer._endpointSerializer = null;
            rangeSerializer._fieldNames = c54712RJs;
            rangeSerializer._shape = enumC38811m2;
            tableSerializer = rangeSerializer;
        } else {
            if (!AbstractC41802Jnr.class.isAssignableFrom(cls)) {
                if (C83803uq.class.isAssignableFrom(cls) || C83813ur.class.isAssignableFrom(cls) || AbstractC47615MlK.class.isAssignableFrom(cls) || C31701Wa.class.isAssignableFrom(cls) || AbstractC63062tG.class.isAssignableFrom(cls)) {
                    return ToStringSerializer.A00;
                }
                if (AbstractC88604Ay.class.isAssignableFrom(cls)) {
                    return new StdDelegatingSerializer(C1n5.A00(abstractC38111ku, Iterable.class), null, RDL.A00);
                }
                return null;
            }
            AbstractC38111ku abstractC38111kuA002 = C1n5.A00(abstractC38111ku, AbstractC41802Jnr.class);
            TableSerializer tableSerializer2 = new TableSerializer(abstractC38111kuA002);
            tableSerializer2._type = abstractC38111kuA002;
            tableSerializer2._property = null;
            tableSerializer2._rowSerializer = null;
            tableSerializer2._columnSerializer = null;
            tableSerializer2._valueTypeSerializer = null;
            tableSerializer2._valueSerializer = null;
            tableSerializer2._rowMapSerializer = null;
            tableSerializer = tableSerializer2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tableSerializer;
    }
}
