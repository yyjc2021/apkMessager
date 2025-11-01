package p000X;

import java.io.Serializable;
import java.text.DateFormat;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: X.1lJ */
/* loaded from: classes2.dex */
public final class C38361lJ implements Serializable {
    public static final TimeZone A00 = TimeZone.getTimeZone("UTC");
    public static final long serialVersionUID = 1;
    public final AbstractC72673Vr _accessorNaming;
    public final AbstractC72713Vx _annotationIntrospector;
    public final C4BR _cacheProvider;
    public final C4UZ _classIntrospector;
    public final DateFormat _dateFormat;
    public final C38301lD _defaultBase64;
    public final AbstractC69123Ek _handlerInstantiator = null;
    public final Locale _locale;
    public final C72653Vp _propertyNamingStrategy;
    public final TimeZone _timeZone;
    public final C38101kt _typeFactory;
    public final C4ZJ _typeResolverBuilder;
    public final AbstractC54709RJo _typeValidator;

    public C38361lJ(C38301lD c38301lD, AbstractC72713Vx abstractC72713Vx, C72653Vp c72653Vp, C4BR c4br, AbstractC72673Vr abstractC72673Vr, C4UZ c4uz, AbstractC54709RJo abstractC54709RJo, C4ZJ c4zj, C38101kt c38101kt, DateFormat dateFormat, Locale locale, TimeZone timeZone) {
        this._classIntrospector = c4uz;
        this._annotationIntrospector = abstractC72713Vx;
        this._propertyNamingStrategy = c72653Vp;
        this._typeFactory = c38101kt;
        this._typeResolverBuilder = c4zj;
        this._dateFormat = dateFormat;
        this._locale = locale;
        this._timeZone = timeZone;
        this._defaultBase64 = c38301lD;
        this._typeValidator = abstractC54709RJo;
        this._accessorNaming = abstractC72673Vr;
        this._cacheProvider = c4br;
    }
}
